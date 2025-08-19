package JavaCore;

public class AustralianTraffic implements CentralTraffic, ContinentalTraffic {

	public static void main(String[] args) {
		
		CentralTraffic a = new AustralianTraffic();
		a.redStop();
		a.flashYellow();
		a.greenGo();
		
		System.out.println();
		
		AustralianTraffic at = new AustralianTraffic();
		at.walkOnSymbol();
		
		ContinentalTraffic ct = new AustralianTraffic();
		ct.trainSymbol();

	}

	@Override
	public void greenGo() {
		System.out.println("greenGo Implementation");
		
	}

	@Override
	public void redStop() {
		System.out.println("redStop Implementation");
	}
	
	public void walkOnSymbol() {
		System.out.println("walking Australia");
	}


	@Override
	public void flashYellow() {
		System.out.println("FlashYellow Implementation");
		
	}

	@Override
	public void trainSymbol() {
		System.out.println("TrainSymbol Implementation");
		
	}

	
}


