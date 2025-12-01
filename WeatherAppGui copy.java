import org.json.simple.JSONObject;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class WeatherAppGui extends JFrame  {

    private JSONObject weatherData;

    public WeatherAppGui(){

        super("Weather app");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450,650);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);

        addGuiComponents();


    }
    private void addGuiComponents(){
        JTextField searchField = new JTextField();
        searchField.setBounds(15,15,351,45);

        searchField.setFont(new Font("Dialog", Font.PLAIN, 24));
        add(searchField);


        JLabel weatherConditionImage = new JLabel(loadImage("src/assets/cloudy.png"));
        weatherConditionImage.setBounds(0,125,450,217);
        add(weatherConditionImage);

        JLabel temperatureLabel = new JLabel("-------");
        temperatureLabel.setBounds(0, 350, 450, 54);
        temperatureLabel.setFont(new Font("Dialog", Font.BOLD, 40));
        temperatureLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(temperatureLabel);

        JLabel weatherDescription = new JLabel("----");
        weatherDescription.setBounds(0,405,450,36);
        weatherDescription.setFont(new Font("Dialog", Font.PLAIN, 32));
        weatherDescription.setHorizontalAlignment(SwingConstants.CENTER);
        add(weatherDescription);

        JLabel humidityImage = new JLabel(loadImage("src/assets/humidity.png"));
        humidityImage.setBounds(15,500,74,66);
        add(humidityImage);

        JLabel humidityDescription = new JLabel("<html><b>Humidity</b> ----%</html>");
        humidityDescription.setBounds(90,500,85,55);
        humidityDescription.setFont(new Font("Dialog", Font.PLAIN, 16));
        add(humidityDescription);

        JLabel windSpeedImage = new JLabel(loadImage("src/assets/windspeed.png"));
        windSpeedImage.setBounds(220,500,74,66);
        add(windSpeedImage);

        JLabel windSpeedDescription = new JLabel("<html><b>Wind </b> ----/h</html>");
        windSpeedDescription.setBounds(310,500,85,55);
        windSpeedDescription.setFont(new Font("Dialog", Font.PLAIN, 16));
        add(windSpeedDescription);

        JButton searchButton = new JButton(loadImage("src/assets/search.png"));

        searchButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        searchButton.setBounds(375, 15, 47, 45);
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String userInput = searchField.getText();
                if (userInput.replaceAll("\\s", "").length() <= 0)
                {
                    System.out.println("Please enter a valid search string.");
                    return;
                }
                weatherData = WeatherApp.getWeatherData(userInput);
                String weatherCondition = (String) weatherData.get("weather_condition");

                switch (weatherCondition) {

                    case "Clear":
                        weatherConditionImage.setIcon(loadImage("src/assets/clear.png"));
                        break;
                    case "Rainy":
                        weatherConditionImage.setIcon(loadImage("src/assets/rain.png"));
                        break;
                    case "Cloudy":
                        weatherConditionImage.setIcon(loadImage("src/assets/cloudy.png"));
                        break;
                    case "Snow":
                        weatherConditionImage.setIcon(loadImage("src/assets/snow.png"));
                        break;
                }

                double temperature = (double) weatherData.get("temperature");
                temperatureLabel.setText(temperature + "C°");

                weatherDescription.setText(weatherCondition);

                long humidity = (long) weatherData.get("humidity");
                humidityDescription.setText("<html><b>Humidity</b> " + humidity + "%</html>");

                double windSpeed = (double) weatherData.get("windSpeed");
                windSpeedDescription.setText("<html><b>" + windSpeed + "km/h</html>");
            }

        });
        {


        }
        add(searchButton);
    }
    private ImageIcon loadImage(String resourcePath){
        try{
            BufferedImage image = ImageIO.read(new File(resourcePath));

            return new ImageIcon(image);
        }catch(IOException e){
            e.printStackTrace();
        }
        System.out.println("Image not found");
        return null;
    }

}

