package lotto.exception;

import java.util.List;

public class Validator {
    public static int parsePositiveInt(String value) {
        try {
            int number = Integer.parseInt(value);

            if (number <= 0)
                throw new IllegalArgumentException();

            return number;

        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("[ERROR] 양의 정수를 입력해야 합니다.");
        }
    }

    public static void validateAmount(int amount) {
        if (amount % 1000 != 0)
            throw new IllegalArgumentException("[ERROR] 1000원 단위로 입력해야 합니다.");
    }

    public static void validateSize(List<Integer> numbers) {
        if (numbers.size() != 6)
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
    }
}
