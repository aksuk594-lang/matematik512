import java.util.Scanner;

public class YaşProgramı {
	static void menuYaz() {
		System.out.println("1-listele 2-indirimli kişi sayısı 3-En büyük yaş 0-Çıkış");
		System.out.print("Seçiminiz:");
	}
	static void listele(int[] dizi) {
		for(int i = 0;i<dizi.length;i++) {
			System.out.println((i + 1) + ".kişi:" + dizi[i]+ " yaşında");
		}
	}
	static int indirimliSayısı(int[]dizi) {
		int sayaç = 0;
		for(int i = 0;i<dizi.length;i++) {
			if(dizi[i]<10) {
				sayaç++;
			}
		}
		return sayaç;
	}
	static int enBüyükYaş(int[]dizi) {
		int enBüyük = dizi[0];
		for(int i = 0;i<dizi.length;i++) {
			if(dizi[i]>enBüyük) {
				enBüyük= dizi[i];
			}
		}
		return enBüyük;
	}

	public static void main(String[] args) {
		Scanner giriş = new Scanner(System.in);
		int[] yaşlar = {18,9,19,8,30,28};
		int seçim;
		do {
			menuYaz();
			seçim = giriş.nextInt();
			if(seçim == 1) {
			listele(yaşlar);
		    }else if(seçim == 2) {
		    	System.out.println("İndirimli kişi sayısı:"+indirimliSayısı(yaşlar));
		    }else if(seçim == 3) {
		    	System.out.println("En büyük yaş:" + enBüyükYaş(yaşlar));
		    }else if(seçim !=0) {
		    	System.out.println("Geçersiz seçim.");
		    }
		}while(seçim !=0);
		System.out.println("Program bitti.");
        

	}

}
