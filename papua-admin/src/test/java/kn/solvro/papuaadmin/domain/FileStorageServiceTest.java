package kn.solvro.papuaadmin.domain;

import kn.solvro.papuaadmin.domain.exception.StorageException;
import org.junit.Before;
import org.junit.Test;
import org.springframework.mock.web.MockMultipartFile;

public class FileStorageServiceTest {

    private static FileStorageService fileStorageService;
    private static final String FILENAME = "filename";

    private MockMultipartFile correctMultipartFile;
    private MockMultipartFile uncorrectMultipartFile;
    private MockMultipartFile emptyMultipartFile;

    @Before
    public void setUp() throws Exception {
        fileStorageService = new FileStorageService();
        correctMultipartFile = new MockMultipartFile("data", FILENAME, "text/plain", "some text".getBytes());
        emptyMultipartFile = new MockMultipartFile("data", FILENAME, "text/plain", new byte[0]);
        uncorrectMultipartFile = new MockMultipartFile("data", "..alamakota", "text/plain", "some text".getBytes());
    }

    @Test
    public void store() {
        fileStorageService.store(correctMultipartFile);
    }

    @Test(expected = StorageException.class)
    public void storeEmpty() {
        fileStorageService.store(emptyMultipartFile);
    }

    @Test(expected = StorageException.class)
    public void storeUncorrect() {
        fileStorageService.store(uncorrectMultipartFile);
    }
}