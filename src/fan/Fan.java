package fan;

public class Fan {
    String color;
    String speed;
    String model;
    int price;
    String warranty;
    private boolean isOn = false;
     FanSpeed speeds;
     int CountOn;
     int CountOff;


    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getSpeed() {
        return speed;
    }

    public void setSpeed(String speed) {
        this.speed = speed;
    }
    public String getModel() {
        return model;
    }
    public void setModel(String model) {
        this.model = model;
    }
    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }
    public String getWarranty() {
        return warranty;
    }
    public void setWarranty(String warranty) {
        this.warranty = warranty;
    }
    public boolean isSwitchOn() {
        return isOn == true;
    }
    public void setSwitchOn(boolean switchOn) {
        isOn = switchOn;
    }
    public void switchOnTheFan(){
        isOn = true;
        speeds = FanSpeed.LOW;
        System.out.println("Starting the fan");
        CountOn++;
    }

    public void switchOfTheFan() {
        isOn = false;
        speeds = FanSpeed.OFF;
        System.out.println("Stopping the fan");
        CountOff++;
    }

    public boolean status() {
        if (isOn == true) {
            return true;
        } else {
            return false;
        }
    }
    public void increase() {
        if (isOn == true) {
            System.out.println("Fan is on ");
            speeds = speeds.increase();
            System.out.println("Fan is " + speeds);
        }
    }
    public void decrease(){
            speeds = speeds.decrease();
            System.out.println("Fan is "+speeds);


    }
    public boolean isSwitcheOn() {
        return isOn;
    }

}