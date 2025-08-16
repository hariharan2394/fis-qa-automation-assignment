package org.mbs.api;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.assertj.core.api.SoftAssertions;
import org.mbs.common.enums.ConfigProperties;
import org.mbs.common.utils.PropertyUtils;
import org.mbs.api.utils.LogUtils;
import org.testng.annotations.Test;
import java.util.List;
import java.util.Map;
import static io.restassured.RestAssured.*;

public class CoinGeckoBitcoinAPITest {
    @Test
    public void bitcoinGetApiTest() throws Exception {

        // Store the Bitcoin GET API Request details - to log in Report
        RequestSpecification request = given().baseUri(PropertyUtils.getProperty(ConfigProperties.API_BASE_URI));

        // Hit the API, verify Status Code and Store the Response details - to log in Report
        Response response = request
                .when()
                .get("coins/bitcoin")
                .then()
                .statusCode(200)
                .extract().response();

        // Log the complete Request and Response details in Report
        LogUtils.logRequest(request);
        LogUtils.logResponse(response);

        SoftAssertions softAssert = new SoftAssertions();

        // Verify the 'market_data.market_cap' object is present in the API Response and has currencies usd,gbp,eur
        Map<String, Long> marketCap = response.jsonPath().getMap("market_data.market_cap");
        softAssert.assertThat(marketCap)
                .as("market_Cap object is null or empty or missing currencies - usd,gbp,eur")
                .isNotNull().isNotEmpty().containsKeys("usd","gbp","eur");
        LogUtils.logStep("Verifying Response -> 'market_Cap' is not null and contains currencies - usd,gbp,eur");

        // Verify the 'market_data.total_volume' object is present in the API Response and has currencies usd,gbp,eur
        Map<String, Long> totalVolume = response.jsonPath().getMap("market_data.total_volume");
        softAssert.assertThat(totalVolume)
                .as("total_Volume object is null or empty or missing currencies - usd,gbp,eur")
                .isNotNull().isNotEmpty().containsKeys("usd","gbp","eur");
        LogUtils.logStep("Verifying Response -> 'total_Volume' is not null and contains currencies - usd,gbp,eur");

        // Verify both 'market_data.market_cap' and 'market_data.total_volume' objects has non-zero values in the currencies - usd,gbp,eur
        List<String> currencyToVerify = List.of("usd","gbp","eur");
        for(String currency: currencyToVerify){
            softAssert.assertThat(marketCap.get(currency))
                    .as("market_cap for currency '%s' is missing or <= 0",currency)
                    .isNotNull().isGreaterThan(0);
            LogUtils.logStep("Verifying Response -> 'market_cap' has '"+currency+"' currency > 0");

            softAssert.assertThat(totalVolume.get(currency))
                    .as("total_volume for currency '%s' is missing or <= 0",currency)
                    .isNotNull().isGreaterThan(0);
            LogUtils.logStep("Verifying Response -> 'total_volume' has '"+currency+"' currency > 0");
        }

        // Verify 'price_change_percentage_24h' is present in the API Response
        softAssert.assertThat(response.jsonPath().getDouble("market_data.price_change_percentage_24h"))
                .as("price_change_percentage_24h is missing")
                .isNotNull().isNotNaN();
        LogUtils.logStep("Verifying Response -> 'price_change_percentage_24h' is not null");

        // Verify 'homepage' links are not empty in the API Response
        softAssert.assertThat(response.jsonPath().getList("links.homepage", String.class))
                .as("Homepage URLs are missing or invalid")
                .allSatisfy(url ->
                        softAssert.assertThat(url)
                                .isNotNull().isNotEmpty().isNotBlank()
                                .startsWithIgnoringCase("http")
                );
        LogUtils.logStep("Verifying Response -> links of 'homepage' is not empty");

        softAssert.assertAll();

        System.out.println("All Response Verifications Passed!!");
    }
}