package inheritances;



class cat {
	void sound() {
		
		System.out.println("meeawooo");
	}
}

class dog extends cat{
	@Override
	void sound() {
		System.out.println("vayww");
	}
}


class lion extends cat{
	@Override
	void sound() {
		System.out.println("aaaaaa");
	}
}
public class animal  {
	public static void main(String[] args) {
		lion so =new lion();
		so.sound();
		
		cat ca =new cat();
		ca.sound();
		
		dog dof =new dog();
		dof.sound();
		
		
		
		
		
	}

}
