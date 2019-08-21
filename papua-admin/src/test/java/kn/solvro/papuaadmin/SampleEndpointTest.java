package kn.solvro.papuaadmin;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class SampleEndpointTest {

    SampleEndpoint sampleEndpoint;

    @Before
    public void setUp() throws Exception {
        sampleEndpoint = new SampleEndpoint();
    }

    @Test
    public void index() {
        assertEquals("index", sampleEndpoint.index());
    }

}