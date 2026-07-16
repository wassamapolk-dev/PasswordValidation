// ดูโจทย์ วิธีทำใน README.md
// หน้าที่ของคุณ: ออกแบบ test เอง แล้วเติม check(...) ให้ครบทุก branch
public class TestRunner {

    static int pass = 0, fail = 0;

    static void check(String name, boolean ok) {
        if (ok) { pass++; System.out.println("  [PASS] " + name); }
        else    { fail++; System.out.println("  [FAIL] " + name); }
    }

     public static void main(String[] a) {
        boolean ea = false;
        assert ea = true;
        if (!ea) System.out.println("** คำเตือน: assertion ปิดอยู่ รันด้วย  java -ea TestRunner **");

        System.out.println("== Password Validation ==");

        // ตัวอย่าง assertion ปกติ (ตัวแทนกลุ่ม valid)
        check("'Abcdef12' valid", PasswordValidator.validate("Abcdef12"));

        // ตัวอย่างแพตเทิร์นทดสอบ "ต้อง throw" ด้วย try/catch
        boolean threw = false;
        try { PasswordValidator.validate(null); }
        catch (IllegalArgumentException e) { threw = true; }
        check("null -> throws IllegalArgumentException", threw);


        // TODO: R2 - boundary ความยาว (เช่น 7, 8, 20, 21)
        check("pass len = 7 ",  PasswordValidator.validate("Abcdef2") == false) ;
        check("pass len = 8 ",  PasswordValidator.validate("ABcd1w23") ==true) ;
        check("pass len = 20 ",  PasswordValidator.validate("AssAssasasasasasasa1") == true) ;
        check("pass len = 21 ",  PasswordValidator.validate("ABcd12345678912345678") == false) ;
        // TODO: R3 - ไม่มีตัวพิมพ์ใหญ่ -> false
        check("pass no upper ",  PasswordValidator.validate("AAAJFJAJA") == false) ;
        // TODO: R4 - ไม่มีตัวพิมพ์เล็ก -> false
        check("pass no Lowercase ",  PasswordValidator.validate("ashdhuwjahf") == false) ;
        // TODO: R5 - ไม่มีตัวเลข -> false
        check("pass no number ",  PasswordValidator.validate("12121542") == false) ;
        // TODO: R6 - มีช่องว่าง -> false
        check("pass no space ",  PasswordValidator.validate("       ") == false) ;
        // TODO: boundary อื่นๆ ที่คุณคิดว่าจำเป็น

        System.out.println("==================================");
        System.out.printf("PASS %d / FAIL %d%n", pass, fail);
        System.out.println("==================================");
        System.exit(fail == 0 ? 0 : 1);
    }
}
