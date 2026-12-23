import Assets.Asset;
import Assets.AvailableState;
import Windows.Login.WindowLogin;
import Windows.Main.WindowMain;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

       Asset nuevo = new Asset((long) 2L,"coso",new AvailableState());
        nuevo.action();
        nuevo.loan();
        nuevo.action();
       /* WindowMain window = new WindowMain();*/
        WindowLogin windowLogin = new WindowLogin();
        windowLogin.setVisible(true);
        System.out.println(nuevo.getId_asset());


    }
}