package kn.solvro.papuaadmin.api;

import kn.solvro.papuaadmin.api.models.responses.StringResponse;
import kn.solvro.papuaadmin.domain.FileStorageService;
import kn.solvro.papuaadmin.domain.exception.StorageException;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/survey")
@RequiredArgsConstructor
public class SurveyEndpoints {

    private final FileStorageService storageService;

    @PostMapping(value = "/upload",  headers = "content-type=multipart/*")
    public StringResponse handleFileUpload(@RequestParam("file") MultipartFile file) throws StorageException {
        storageService.store(file);
        return new StringResponse("File " + file.getOriginalFilename() + " successfully uploaded!");
    }
}
