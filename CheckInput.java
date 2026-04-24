//FIXME: Блочный комментарий вместо Javadoc. Отступы 4 пробела вместо 2. 
// Неправильный порядок модификаторов.
/*
 * Класс, содержащий методы для проверки пользовательского ввода
/

import java.util.Scanner;

public class CheckInput {
    private final static Scanner in = new Scanner(System.in);

    // Метод, проверяющий ввод пользователя и возвращающий целое положительное
    public int checkPositive() {
        int x;
        float tryX = in.nextFloat();
        while (tryX % 1 != 0 || tryX < 0) {
            if (tryX % 1 != 0) {
                System.out.println("Ошибка: число должно быть целочисленным");
                System.out.print("Попробуйте ещё раз: ");
                tryX = in.nextFloat();
            }
            if (tryX <= 0) {
                System.out.println("Ошибка: число должно быть больше нуля");
                System.out.print("Попробуйте ещё раз: ");
                tryX = in.nextFloat();
            }
        }
        x = (int) tryX;
        return x;
    }

    // Метод, проверяющий ввод пользователя и возвращающий целое
    public int checkInt() {
        int x;
        float tryX = in.nextFloat();
        while (tryX % 1 != 0) {
            if (tryX % 1 != 0) {
                System.out.println("Ошибка: число должно быть целочисленным");
                System.out.print("Попробуйте ещё раз: ");
                tryX = in.nextFloat();
            }
        }
        x = (int) tryX;
        return x;
    }

    public static int[] readNumbers(String prompt, int expectedCount) {
        if (in.hasNextLine()) {
            in.nextLine(); // очищаем буфер
        }
        while (true) {
            System.out.print(prompt);
            String input = in.nextLine().trim();
            
            if (input.isEmpty()) {
                System.out.println("Ошибка: введите " + expectedCount + " чисел через пробел");
                continue;
            }
            
            String[] parts = input.split("\\s+");
            
            if (parts.length < expectedCount) {
                System.out.println("Ошибка: ожидается " + expectedCount + " чисел, получено " + parts.length);
                continue;
            }
            
            try {
                int[] numbers = new int[expectedCount];
                for (int i = 0; i < expectedCount; i++) {
                    numbers[i] = Integer.parseInt(parts[i]);
                }
                return numbers;
                
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите корректные целые числа");
            }
        }
    }
}
}
*/

//FIXTO:
/**
 * Класс, содержащий методы для проверки пользовательского ввода.
 */
import java.util.Scanner;

public class CheckInput {
  private static final Scanner in = new Scanner(System.in);

  /**
   * Проверяет ввод пользователя и возвращает целое положительное число.
   *
   * @return введенное целое положительное число
   */
  public int checkPositive() {
    float tryX = in.nextFloat();
    while (tryX % 1 != 0 || tryX < 0) {
      if (tryX % 1 != 0) {
        System.out.println("Ошибка: число должно быть целочисленным");
        System.out.print("Попробуйте ещё раз: ");
        tryX = in.nextFloat();
      }
      if (tryX <= 0) {
        System.out.println("Ошибка: число должно быть больше нуля");
        System.out.print("Попробуйте ещё раз: ");
        tryX = in.nextFloat();
      }
    }
    return (int) tryX;
  }

  /**
   * Проверяет ввод пользователя и возвращает целое число.
   *
   * @return введенное целое число
   */
  public int checkInt() {
    float tryX = in.nextFloat();
    while (tryX % 1 != 0) {
      // Удалено избыточное условие if (tryX % 1 != 0)
      System.out.println("Ошибка: число должно быть целочисленным");
      System.out.print("Попробуйте ещё раз: ");
      tryX = in.nextFloat();
    }
    return (int) tryX;
  }

  /**
   * Запрашивает у пользователя ввод определенного количества чисел через пробел.
   *
   * @param prompt        сообщение для вывода перед запросом ввода
   * @param expectedCount ожидаемое количество чисел
   * @return массив считанных целых чисел
   */
  public static int[] readNumbers(String prompt, int expectedCount) {
    if (in.hasNextLine()) {
      in.nextLine(); // очищаем буфер
    }
    while (true) {
      System.out.print(prompt);
      String input = in.nextLine().trim();

      if (input.isEmpty()) {
        System.out.println("Ошибка: введите " + expectedCount + " чисел через пробел");
        continue;
      }

      String[] parts = input.split("\\s+");

      if (parts.length < expectedCount) {
        // Перенос строки из-за лимита в 100 символов (раздел 4.5.2)
        System.out.println(
            "Ошибка: ожидается " + expectedCount + " чисел, получено " + parts.length);
        continue;
      }

      try {
        int[] numbers = new int[expectedCount];
        for (int i = 0; i < expectedCount; i++) {
          numbers[i] = Integer.parseInt(parts[i]);
        }
        return numbers;

      } catch (NumberFormatException e) {
        System.out.println("Ошибка: введите корректные целые числа");
      }
    }
  }
}