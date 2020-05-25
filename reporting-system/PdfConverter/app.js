import markdownpdf from 'markdown-pdf';
import { readFileSync, readdirSync } from "fs";
import { join, sep as pathSeparator } from "path";
import uniqueFileName from "unique-file-name";

try {
   readFiles();
} catch (error) {
   if (error instanceof ReferenceError || error instanceof MediaError) {
      console.error(error.message);
   } else if (error.code == 'ENOENT') {
      console.error("Wrong input path. No files found")
   } else {
      console.error(error);
   }
}


async function readFiles() {
   const { inFilePath, outFilePath } = validateParams(process.argv);

   const fileNames = getFileNames(inFilePath);
   const { outReportName, baseReportContent } = await getBaseReport(inFilePath, outFilePath, fileNames);
   const listContent = getListsContent(fileNames); 

   saveMarkdown(
      inFilePath,
      baseReportContent + listContent + '</div>',
      outReportName,
   );
}

function validateParamList(args, inArgIndex, outArgIndex, inputDirectory) {
   if (inArgIndex == -1) {
      if (!inputDirectory) {
         throw new ReferenceError('Param --in is required');
      }
   } else if (args.length <= inArgIndex + 1) {
      throw new ReferenceError('No location read from');
   } 
   if (outArgIndex == -1) {
      throw new ReferenceError('Param --out is required');
   } else if (args.length <= outArgIndex + 1) {
      throw new ReferenceError('No location of file to save');
   }
}

function validateParams(params) {
   const inArgIndex = params.findIndex(item => item == '--in');
   const outArgIndex = params.findIndex(item => item == '--out');
   validateParamList(process.argv, inArgIndex, outArgIndex, process.env.inputDirectory);

   const inFilePath = inArgIndex == -1 ? process.env.inputDirectory : params[inArgIndex + 1];
   return {
      inFilePath,
      outFilePath: params[outArgIndex + 1],
   }
}

function getFileNames(inputPath) {
   const filenames = readdirSync(inputPath)
      .filter(fileName => /.md$/.test(fileName))
      .map(fileName => join(inputPath, fileName));
   if (filenames.length == 0) {
      throw new ReferenceError('No files in inpput directory');
   }
   return filenames;
}

async function getOutputReportName(inputPath, outputPath, baseReportName) {
   baseReportName = baseReportName.replace(inputPath, '')
      .replace(pathSeparator, '')
      .replace('base_', '')
      .replace('.md', '.pdf');

   const namer = uniqueFileName({
      format: '%b%i%e',
      dir: outputPath,
      touch: false
   });

   return await namer(baseReportName, (err, pdfReportName) => {
      if (err) {
         throw new MediaError('Unable to create unique filename');
      } else {
         return pdfReportName;
      }
   });
}

async function getBaseReport(inputPath, outputPath, fileNames) {
   const baseReportName = fileNames.find(fileName => /base_/.test(fileName));
   const baseReportContent = readFileSync(baseReportName);
   const outReportName = await getOutputReportName(inputPath, outputPath, baseReportName);

   return {
      outReportName,
      baseReportContent,
   }
}

function getListsContent(fileNames) {
   return fileNames.filter(fileName => /list_/.test(fileName))
      .map(fileName => {
         return '<div style="page-break-after: always;"></div>\n'.concat(readFileSync(fileName));
      }).join('\n');
}

function saveMarkdown(inputPath, markdownCode, outFilePath) {
   markdownpdf({
      cssPath: join(inputPath, 'resources', 'styles.css'),
      cwd: inputPath,
      remarkable: {
         html: true,
         breaks: true,
      },
      paperBorder: '0cm',
   }).from.string(markdownCode).to(outFilePath, () => {
      console.log("Done");
   });
}
