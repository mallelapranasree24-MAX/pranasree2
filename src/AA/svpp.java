package AA;

	class InsufficientBalanceException extends Exception{
		InsufficientBalanceException(String message){
			super(message);
		}
	}
	public class svpp {
		static void withdraw(int balance,int amount) throws InsufficientBalanceException{
			if(amount>balance) {
				throw new InsufficientBalanceException(
					"Insufficient balance");
				}
				System.out.println("withdraw complete");
			}
			public static void main(String[] args) {
				int balance =10000;
				try {
					withdraw(balance,5000);
				}
				catch(InsufficientBalanceException e) {
					System.out.println(e.getMessage());
				}
			
			}

	}


