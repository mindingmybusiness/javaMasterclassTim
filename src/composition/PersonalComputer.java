package composition;

public class PersonalComputer extends Product {
	private ComputerCase computerCase;
	private Monitor monitor;
	private MotherBoard motherBoard;
	public PersonalComputer(String manufacturer, String model, ComputerCase computerCase, Monitor monitor,
			MotherBoard motherBoard) {
		super(manufacturer, model);
		this.computerCase = computerCase;
		this.monitor = monitor;
		this.motherBoard = motherBoard;
	}
	public ComputerCase getComputerCase() {
		return computerCase;
	}
	
	public Monitor getMonitor() {
		return monitor;
	}
	
	public MotherBoard getMotherBoard() {
		return motherBoard;
	}
	
	private void drawLogo() {
		monitor.drawPixelAt(10, 10, "red");
	}
	
	public void powerUp() {
		computerCase.pressPowerButton();
		drawLogo();	
	}
	
	
	

}
