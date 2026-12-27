
public class ÜsAlma {
	static int usAl(int taban, int us) {
		int sonuc = 1;
		for (int i = 1;i<=us; i++) {
			sonuc = sonuc*taban;
		}
		return sonuc;
	}

	public static void main(String[] args) {
		System.out.println("2 üzeri 5 ="+ usAl(2, 5));
		System.out.println("3 üzeri 4 ="+ usAl(3, 4));
		System.out.println("7 üzeri 0 ="+ usAl(7, 0));
		

	}

}
