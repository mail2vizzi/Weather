package sysint;

import com.weather.Forecast;
import com.weather.Forecaster;
import org.jmock.Mockery;
import org.junit.Before;

public class WeatherForecastServiceTest {

    private Mockery context;
    private WeatherForecastService weatherForecasterProxyService;
    private Forecast mockForecast;
    private Forecaster forecastProvider;

    @Before
    public void setUp() {
        context = new Mockery();
        forecastProvider = context.mock(Forecaster.class);
        mockForecast = context.mock(Forecast.class, "forecast1");
    }
}
