package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.Lotto;
import lotto.exception.Validator;

import java.util.Arrays;
import java.util.List;


public class LottoView {

    public int inputAmount() {
        while (true) {
            try {
                System.out.println("구입금액을 입력해 주세요.");
                String raw = Console.readLine();
                int amount = Validator.parsePositiveInt(raw);
                Validator.validateAmount(amount);
                return amount;
            } catch (IllegalArgumentException e) {
                printError(e);
            }
        }
    }

    public void printLotto(List<Lotto> lottoList) {
        for(Lotto value : lottoList) {
            System.out.println(value.getNumbers().toString());
        }
    }


    private void printError(Exception e) {
        System.out.println(e.getMessage());
    }
}
