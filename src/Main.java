class InvalidNumberFormatException extends Exception {
    public InvalidNumberFormatException(String message) {
        super(message);
    }
}

class TextToNumberConverter {
    private final String[] hundreds = {"сто", "двести", "триста", "четыреста", "пятьсот", "шестьсот", "семьсот", "восемьсот", "девятьсот"};
    private final String[] decades = {"десять", "двадцать", "тридцать", "сорок", "пятьдесят", "шестьдесят", "семьдесят", "восемьдесят", "девяносто"};
    private final String[] teens = {"одиннадцать", "двенадцать", "тринадцать", "четырнадцать", "пятнадцать", "шестнадцать", "семнадцать", "восемнадцать", "девятнадцать"};
    private final String[] units = {"один", "два", "три", "четыре", "пять", "шесть", "семь", "восемь", "девять"};

    public int textToNumber(String text) throws InvalidNumberFormatException {
        if (text.trim().isEmpty()) {
            throw new InvalidNumberFormatException("Строка не должна быть пустой.");
        }

        String[] words = text.split("\\s+");
        int result = 0;
        boolean hasHundreds = false;
        boolean hasTens = false;
        boolean hasUnits = false;
        boolean hasError = false;

        for (String word : words) {
            if (!hasError) {
                for (int i = 0; i < hundreds.length; i++) {
                    if (word.equals(hundreds[i])) {
                        if (hasHundreds) {
                            hasError = true;
                            break;
                        }
                        result += (i + 1) * 100;
                        hasHundreds = true;
                        continue;
                    }
                }
            }

            if (!hasError) {
                for (int i = 0; i < teens.length; i++) {
                    if (word.equals(teens[i])) {
                        if (hasTens || hasUnits) {
                            hasError = true;
                            break;
                        }
                        result += 11 + i;
                        hasTens = true;
                        hasUnits = true;
                        continue;
                    }
                }
            }

            if (!hasError) {
                for (int i = 0; i < decades.length; i++) {
                    if (word.equals(decades[i])) {
                        if (hasTens) {
                            hasError = true;
                            break;
                        }
                        result += (i + 1) * 10;
                        hasTens = true;
                        continue;
                    }
                }
            }

            if (!hasError) {
                for (int i = 0; i < units.length; i++) {
                    if (word.equals(units[i])) {
                        if (hasUnits) {
                            hasError = true;
                            break;
                        }
                        result += i + 1;
                        hasUnits = true;
                        continue;
                    }
                }
            }

            if (hasError) {
                throw new InvalidNumberFormatException("Некорректное число.");
            }
        }

        if (result < 100 || result > 999) {
            throw new InvalidNumberFormatException("Число должно быть трёхзначным.");
        }

        return result;
    }
}

public class Main {
    public static void main(String[] args) {
        TextToNumberConverter converter = new TextToNumberConverter();

        try {
            String input = "шестьсот пятьдесят три";
            int number = converter.textToNumber(input);
            System.out.println(input + ": " + number);

            String input2 = "сто пять";
            int number2 = converter.textToNumber(input2);
            System.out.println(input2 + ": " + number2);

            String input3 = "сто сто восемнадцать";
            int number3 = converter.textToNumber(input3);
            System.out.println(input3 + ": " + number3);

        } catch (InvalidNumberFormatException error) {
            System.out.println("Ошибка: " + error.getMessage());
        }
    }
}