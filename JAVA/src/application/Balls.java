package application;

public class Balls extends SportsBag{
	//Encapsulation
		private int dia;
		int getDia() {
			return dia;
		}
		void setDia(int dia) {
			this.dia=dia;
		}
		Balls(){
			
		}
		Balls(int dia){
			this.dia=dia;
		}
		public  void tennis() {
			System.out.println(dia);
			
		}
		public void volley() {
			
		}
}
