package base;

import org.junit.Before;
import utils.ApiUtils;

public class BaseTest {
    protected String accessToken;

    @Before
    public void setup() {
        accessToken = ApiUtils.getAuthToken();
    }
}
