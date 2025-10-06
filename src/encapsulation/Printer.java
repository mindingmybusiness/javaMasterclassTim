package encapsulation;

public class Printer {
	
	private int tonerLevel;
	private int pagesPrinted;
	private boolean duplex;
	
	public Printer(int tonerLevel, boolean duplex) {
		this.pagesPrinted = 0;
		
		this.tonerLevel =(tonerLevel <0 || tonerLevel >100)? -1: tonerLevel;
		this.duplex = duplex;
	}

	public int addToner(int tonerAmount) {
		if(tonerAmount < 0 || tonerAmount>100) {
			return -1;
		}else{
			tonerLevel = tonerLevel+tonerAmount;
			if(tonerLevel > 100 || tonerLevel <0 ) {
				return -1;
			}else {
				return tonerLevel;
			}
		}
		
	}
	
	public int printPages(int pages) {
		
		int pagesToPrint = pages;
		if(duplex) {
			System.out.println("It is a duplex printer");
			pagesPrinted = pagesToPrint/2 + pagesToPrint %2;
		}else {
			pagesPrinted = pagesToPrint;
		}
		return pagesPrinted;
	}

	public int getPagesPrinted() {
		return pagesPrinted;
	}
	
	

}
