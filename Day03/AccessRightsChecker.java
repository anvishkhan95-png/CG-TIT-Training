public class AccessRightsChecker {
    public static void main(String[] args) {

        int permissionCode = 5;

        int viewFlag = 1;
        int editFlag = 2;
        int deleteFlag = 4;

        if ((permissionCode & viewFlag) != 0) {
            System.out.println("View: Yes");
        } else {
            System.out.println("View: No");
        }

        if ((permissionCode & editFlag) != 0) {
            System.out.println("Edit: Yes");
        } else {
            System.out.println("Edit: No");
        }

        if ((permissionCode & deleteFlag) != 0) {
            System.out.println("Delete: Yes");
        } else {
            System.out.println("Delete: No");
        }
    }
}
