package kn.solvro.papuaadmin.api;

import kn.solvro.papuaadmin.domain.FileStorageService;
import kn.solvro.papuaadmin.domain.exception.StorageException;
import org.junit.Before;
import org.junit.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.hamcrest.Matchers.is;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

public class SurveyEndpointsTest {

    private static final String FILENAME = "filename";
    private static final String UNCORRECT_FILENAME = "..filename";

    @Mock
    private static FileStorageService fileStorageService;

    private MockMultipartFile multipartFile;
    private MockMultipartFile multipartEmptyFile;
    private MockMultipartFile multipartUncorrectNameFile;

    private MockMvc mockMvc;

    @Before
    public void setUp() throws Exception {
        MockitoAnnotations.initMocks(this);

        SurveyEndpoints surveyEndpoints = new SurveyEndpoints(fileStorageService);

        multipartFile =
                new MockMultipartFile("file", FILENAME, MediaType.TEXT_PLAIN_VALUE, "some text".getBytes());

        multipartEmptyFile =
                new MockMultipartFile("file", FILENAME, MediaType.TEXT_PLAIN_VALUE, new byte[0]);

        multipartUncorrectNameFile =
                new MockMultipartFile("file", UNCORRECT_FILENAME, MediaType.TEXT_PLAIN_VALUE, "some text".getBytes());

        mockMvc = MockMvcBuilders
                .standaloneSetup(surveyEndpoints)
                .build();
    }

    @Test
    public void handleFileUpload() throws Exception {

        mockMvc.perform(MockMvcRequestBuilders.multipart("/survey/upload")
                .file(multipartFile))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data", is(FILENAME + " uploaded!")));

        verify(fileStorageService, times(1)).store(multipartFile);
    }

    @Test
    public void handleFileUploadEmptyFile() throws Exception {

        Mockito.doThrow(new StorageException("Failed to store empty file " + FILENAME))
                .when(fileStorageService).store(multipartEmptyFile);

        mockMvc.perform(MockMvcRequestBuilders.multipart("/survey/upload")
                .file(multipartEmptyFile))
                .andExpect(status().isBadRequest());

        verify(fileStorageService, times(1)).store(multipartEmptyFile);
    }


    @Test
    public void handleFileUploadUnCorrectFilename() throws Exception {

        Mockito.doThrow(new StorageException("Cannot store file with relative path outside current directory " + UNCORRECT_FILENAME))
                .when(fileStorageService).store(multipartUncorrectNameFile);

        mockMvc.perform(MockMvcRequestBuilders.multipart("/survey/upload")
                .file(multipartUncorrectNameFile))
                .andExpect(status().isBadRequest());

        verify(fileStorageService, times(1)).store(multipartUncorrectNameFile);
    }
}