interface DisplayDevice {
    void display(String content);

    void turnOn();

    void turnOff();
}

class Monitor implements DisplayDevice {
    @Override
    public void display(String content) {
        System.out.println("Monitor displays: " + content);
    }

    @Override
    public void turnOn() {
        System.out.println("Monitor turned ON.");
    }

    @Override
    public void turnOff() {
        System.out.println("Monitor turned OFF.");
    }
}

class Projector implements DisplayDevice {
    @Override
    public void display(String content) {
        System.out.println("Projector shows: " + content);
    }

    @Override
    public void turnOn() {
        System.out.println("Projector powered ON.");
    }

    @Override
    public void turnOff() {
        System.out.println("Projector powered OFF.");
    }
}

class VRHeadset implements DisplayDevice {
    @Override
    public void display(String content) {
        System.out.println("VR Headset immerses player in: " + content);
    }

    @Override
    public void turnOn() {
        System.out.println("VR Headset activated.");
    }

    @Override
    public void turnOff() {
        System.out.println("VR Headset deactivated.");
    }
}

abstract class GameController {
    protected DisplayDevice device;

    public GameController(DisplayDevice device) {
        this.device = device;
    }

    public abstract void startGame(String game);
    public abstract void stopGame();

    public void setDevice(DisplayDevice device) {
        this.device = device;
        System.out.println("Device switched!");
    }
}

class BasicController extends GameController {
    public BasicController(DisplayDevice device) {
        super(device);
    }

    @Override
    public void startGame(String game) {
        System.out.println("\nStarting game using Basic Controller...");
        device.turnOn();
        device.display("Launching " + game);
    }

    @Override
    public void stopGame() {
        System.out.println("Stopping game...");
        device.turnOff();
    }
}

class AdvancedController extends GameController {
    public AdvancedController(DisplayDevice device) {
        super(device);
    }

    @Override
    public void startGame(String game) {
        System.out.println("\n Starting game with Advanced Controller...");
        device.turnOn();
        device.display("Running high-quality graphics for: " + game);
    }

    @Override
    public void stopGame() {
        System.out.println("Putting game into sleep mode...");
        device.display("Game paused. You can resume anytime.");
    }

    public void recordGameplay() {
        System.out.println("Recording gameplay footage...");
    }
}

public class Main {
    public static void main(String[] args) {
        DisplayDevice monitor = new Monitor();
        DisplayDevice projector = new Projector();
        DisplayDevice vr = new VRHeadset();

        GameController controller = new BasicController(monitor);
        controller.startGame("Minecraft");
        controller.stopGame();

        controller.setDevice(projector);
        controller.startGame("FIFA 25");
        controller.stopGame();

        GameController proController = new AdvancedController(vr);
        proController.startGame("Half-Life VR");
        ((AdvancedController) proController).recordGameplay();
        proController.stopGame();
    }
}