import java.util.Scanner;

public class PalindromSayılarProgramı {

	public static void main(String[] args) {
		Scanner giriş = new Scanner(System.in);
		System.out.print("Bir sayı giriniz:");
		int sayı = Math.abs(giriş.nextInt());
		
		int geçici = sayı;
		int basamakSayısı = (sayı == 0) ? 1:0;
		while (geçici>0) {
			basamakSayısı++;
			geçici/=10;
		}
		
		
		
        int [] basamaklar = new int[basamakSayısı];
		geçici = sayı;
		for(int i =0;i<basamakSayısı;i++) {
			basamaklar[i] = geçici % 10;
			geçici/=10;
		}
		
		
		
		boolean palindrom = true;
		for(int i = 0;i<basamakSayısı / 2;i++) {
			if(basamaklar[i] != basamaklar[basamakSayısı -1 - i]) {
				palindrom = false;
			    break;
			}
		}
		
		
		if(palindrom) {
			System.out.println("Sayının tersten okunuşu aynı.(palindromdur.)");
		}else {
			System.out.println("Sayının tersten okunuşu aynı değil.(palindrom değil.)");
		  }
		giriş.close();
		}
} 
	

