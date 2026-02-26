public class EventHandler
{
    static public String ERR = "error";
    //обработчик запроса на вычисление числового выражения в одно действие
    //на входе произвольная строка, возможно, завершающаяся '='
    //на выходе релевантный арифметический результат или ERR при ошибке ввода
    //допустимые входные числа: целые, положительные и отрицательные, до 5 разрядов

    static int orderRec = 0;
    static int currRec = -1;

    static String[] results = new String[100];//перенести?


    public static String processEnter(String str)
    {
        final int DIGIT_MAX = 5; // число разрядов
        String result = ERR;

        if (str == null) str = "";
        //устранение пробелов
        str = str.replace(" ", "");
        int place = 0; //положение курсора

        //поиск знака первого операнда: плюс, минус или отсутствует
        int z = 1; // множитель, отвечающий за знак. Минусу соответствует -1
        char a; //текущий символ выражения
        if (!str.isEmpty()) {
            a = str.charAt(0);

            if (a == '-' || a == '+') place++;
            if (a == '-') z = -1;
        }

        //исключение лидирующих нулей
        String oper1 = "";
        while (str.length() > place && str.charAt(place) == '0') {
            oper1 = "0";
            place++;
        }

        //попытка вычленения цифровых разрядов 1-го операнда
        do {
            if (str.length() > place) {
                a = str.charAt(place);
                if (a >= '0' && a <= '9') {
                    oper1 = oper1 + a;
                    place++;
                } else break;
            } else break;
        }
        while (oper1.length() < DIGIT_MAX); //пока не достигнут предел разрядности

        //попытка чтения знака арифметического оператора
        char sign = '+';
        if (str.length() > place) sign = str.charAt(place++);

        //исключение лидирующих нулей
        String oper2 = "";
        while (str.length() > place && str.charAt(place) == '0') {
            oper2 = "0";
            place++;
        }

        //попытка вычленения цифровых разрядов 2-го операнда
        do {
            if (str.length() > place) {
                a = str.charAt(place);
                if (a >= '0' && a <= '9') {
                    oper2 = oper2 + a;
                    place++;
                } else break;
            } else break;
        }
        while (oper2.length() < DIGIT_MAX);

        //если операнды являются числами и знак операции допустимый и хвост нулевой то вычислить результат
        //иначе - вернуть ошибку
        if (!oper1.isEmpty()
                && !oper2.isEmpty()
                && (sign == '+' || sign == '-' || sign == '*' || sign == ':')
                && str.length() == place) {
            int op1 = z * Integer.parseInt(oper1);
            int op2 = Integer.parseInt(oper2);
            int res = 0;

            if (op2 != 0 || sign != ':') // деление на ноль
            {
                switch (sign) // выполнение соответствующего арифметического действия
                {
                    case '+' -> res = op1 + op2;
                    case '-' -> res = op1 - op2;
                    case '*' -> res = op1 * op2;
                    case ':' -> res = op1 / op2;
                }
                result = Integer.toString(res);
            }
        }
        saveResult(str, result);
        return result;
    }

    static int testCase(String testExp, String goodRes)
    {
        String testRes = processEnter(testExp);
        boolean res = testRes.equals(goodRes);
        System.out.println("in " + testExp + " out: " + testRes + (res ? " Done." : " Fail!!!"));

        return res ? 0 : 1;
    }

    public static void main(String[] args)
    {
        int bugCount = 0;

        System.out.println("\nStart of Back-end testing.");

        bugCount += testCase("1+2", "3");
        bugCount += testCase("3-2", "1");
        bugCount += testCase("+4*2", "8");
        bugCount += testCase("2: 2 ", "1");
//        bugCount += testCase("-20+2   ", "-18");
//        bugCount += testCase("5-12", "-7");
//        bugCount += testCase("-20:2", "-10");
//        bugCount += testCase("- 2*5", "-10");
//        bugCount += testCase("-4+4    ", "0");
//        bugCount += testCase("5-5", "0");
//        bugCount += testCase("99999+1 ", "100000");
//        bugCount += testCase("100000-2", ERR);
//        bugCount += testCase("-99999*99999", Integer.toString(-99999 * 99999));
//        bugCount += testCase("100000:1", ERR);
//        bugCount += testCase("0000008+2", "10");
//        bugCount += testCase("       7 +2 3", "30");
//        bugCount += testCase("2:0", ERR);
//        bugCount += testCase("0* 9", "0");
//        bugCount += testCase("1+0+ 6", ERR);
//        bugCount += testCase("2+0+вв", ERR);
//        bugCount += testCase("-3:3-1", ERR);
//        bugCount += testCase("", ERR);
//        bugCount += testCase("4000000", ERR);
//        bugCount += testCase("-50", ERR);
//        bugCount += testCase("++6-7", ERR);
//        bugCount += testCase("-9*", ERR);
//        bugCount += testCase("-5*00000000", "0");
//        bugCount += testCase("44:000000004", "11");
//        bugCount += testCase("0000:00000000", ERR);
//        bugCount += testCase("*", ERR);
//        bugCount += testCase(" ", ERR);
//        bugCount += testCase("50005:50", "1000");
//        bugCount += testCase("n*8", ERR);
//        bugCount += testCase(null, ERR);

        System.out.println("The test is " + (bugCount < 1 ? "success!" : "failed! Count of bugs is " + bugCount));

        System.out.println("\nMemory test\nCount of records: " + orderRec);
        for (int i = 0; i < orderRec; i++) System.out.print(results[i] + "; ");

        System.out.println("\norderRec=" + orderRec + ", currRec=" + currRec);
        for (int i = 1; i < 7; i++) System.out.println(i + " press Down. out:" + stepDown() + ", orderRec=" + orderRec + ", currRec=" + currRec );

        System.out.println();
        for (int i = 0; i < orderRec; i++) System.out.print(results[i] + "; ");
        System.out.println("\norderRec=" + orderRec + ", currRec=" + currRec);

        System.out.println("\norderRec=" + orderRec + ", currRec=" + currRec);
        for (int i = 1; i < 8; i++) System.out.println(i + " press Up. out:" + stepUp() + ", orderRec=" + orderRec + ", currRec=" + currRec );

        System.out.println();
        for (int i = 0; i < orderRec; i++) System.out.print(results[i] + "; ");
        System.out.println("\norderRec=" + orderRec + ", currRec=" + currRec);

    }

    public static void saveResult(String str, String res)
    {
        results[orderRec++] = str + "=" + res;
        currRec = orderRec-1;
    }

    public static String stepDown()
    {
        String res = "memory is empty1";
        currRec++;
        if (orderRec == currRec)   currRec = 0;
        if (orderRec != 0) res = results[currRec];
        return res;
    }

    public static String stepUp()
    {
        String res = "memory is empty";
        currRec--;
        if (currRec < 0)   currRec += orderRec;
        if (orderRec != 0) res = results[currRec];
        return res;
    }
}

