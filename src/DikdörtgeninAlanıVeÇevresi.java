
public class DikdörtgeninAlanıVeÇevresi {
	static  int alanbul(int en, int boy) {
		return en * boy;
	}
	static int çevrebul(int en,int boy) {
		return 2*(en + boy);
	}
	

	public static void main(String[] args) {
		int a = alanbul(4, 6);
		int b = çevrebul(4, 6);
		System.out.println("Alan:"+a);
		System.out.println("Çevre:"+b);
		System.out.println("İki dikdörtgenin toplam alanı:"+ (alanbul(4, 6) + alanbul(2, 3)));
	

	}

}
