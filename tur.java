package six;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

interface Runnable {
    void run(int distance);
    int getRunSpeed();
}

interface Swimmable {
    void swim(int distance);
    int getSwimSpeed();
}

interface Flyable {
    void fly(int distance);
    int getFlySpeed();
}

interface Participant {
    String getName();
    int getEnergy();
    void restoreEnergy();
    void restoreEnergy(int amount);
    String getType();
}

class Robot implements Runnable, Swimmable, Participant {
    private final String name;
    private int energy;
    private final int runSpeed;
    private final int swimSpeed;
    private final Random random = new Random();

    public Robot(String name, int energy, int runSpeed, int swimSpeed) {
        this.name = name;
        this.energy = Math.max(0, Math.min(100, energy));
        this.runSpeed = runSpeed;
        this.swimSpeed = swimSpeed;
    }

    private void checkMalfunction() {
        if (random.nextInt(100) < 10) {
            throw new RuntimeException("У участника " + name + " произошёл отказ механизма!");
        }
    }

    private void consumeEnergy(int distance, int costPer100m) {
        int required = (int) Math.ceil((distance / 100.0) * costPer100m);
        if (energy < required) {
            throw new IllegalStateException(
                    String.format("Участник %s не может выполнить действие: требуется %d энергии, доступно %d.",
                            name, required, energy)
            );
        }
        energy -= required;
    }

    @Override
    public void run(int distance) {
        checkMalfunction();
        consumeEnergy(distance, 10);
        System.out.printf("%s (%s) пробежал %d м со скоростью %d м/с.%n", getType(), name, distance, runSpeed);
    }

    @Override
    public int getRunSpeed() {
        return runSpeed;
    }

    @Override
    public void swim(int distance) {
        checkMalfunction();
        consumeEnergy(distance, 10);
        System.out.printf("%s (%s) проплыл %d м со скоростью %d м/с.%n", getType(), name, distance, swimSpeed);
    }

    @Override
    public int getSwimSpeed() {
        return swimSpeed;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getEnergy() {
        return energy;
    }

    @Override
    public void restoreEnergy() {
        this.energy = 100;
    }

    @Override
    public void restoreEnergy(int amount) {
        this.energy = Math.min(100, this.energy + amount);
    }


    @Override
    public String getType() {
        return "Робот";
    }
}

class Dog implements Runnable, Swimmable, Participant {
    private final String name;
    private int energy;
    private final int runSpeed;
    private final int swimSpeed;

    public Dog(String name, int energy, int runSpeed, int swimSpeed) {
        this.name = name;
        this.energy = Math.max(0, Math.min(100, energy));
        this.runSpeed = runSpeed;
        this.swimSpeed = swimSpeed;
    }

    private void consumeEnergy(int distance, int costPer100m) {
        int required = (int) Math.ceil((distance / 100.0) * costPer100m);
        if (energy < required) {
            throw new IllegalStateException(
                    String.format("Участник %s не может выполнить действие: требуется %d энергии, доступно %d.",
                            name, required, energy)
            );
        }
        energy -= required;
    }

    @Override
    public void run(int distance) {
        consumeEnergy(distance, 15);
        System.out.printf("%s (%s) пробежала %d м со скоростью %d м/с.%n", getType(), name, distance, runSpeed);
    }

    @Override
    public int getRunSpeed() {
        return runSpeed;
    }

    @Override
    public void swim(int distance) {
        consumeEnergy(distance, 15);
        System.out.printf("%s (%s) проплыла %d м со скоростью %d м/с.%n", getType(), name, distance, swimSpeed);
    }

    @Override
    public int getSwimSpeed() {
        return swimSpeed;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getEnergy() {
        return energy;
    }

    @Override
    public void restoreEnergy() {
        this.energy = 100;
    }

    @Override
    public void restoreEnergy(int amount) {
        this.energy = Math.min(100, this.energy + amount);
    }


    @Override
    public String getType() {
        return "Собака";
    }
}

class Duck implements Runnable, Swimmable, Flyable, Participant {
    private final String name;
    private int energy;
    private final int runSpeed;
    private final int swimSpeed;
    private final int flySpeed;

    public Duck(String name, int energy, int runSpeed, int swimSpeed, int flySpeed) {
        this.name = name;
        this.energy = Math.max(0, Math.min(100, energy));
        this.runSpeed = runSpeed;
        this.swimSpeed = swimSpeed;
        this.flySpeed = flySpeed;
    }

    private void consumeEnergy(int distance, int costPer100m) {
        int required = (int) Math.ceil((distance / 100.0) * costPer100m);
        if (energy < required) {
            throw new IllegalStateException(
                    String.format("Участник %s не может выполнить действие: требуется %d энергии, доступно %d.",
                            name, required, energy)
            );
        }
        energy -= required;
    }

    @Override
    public void run(int distance) {
        consumeEnergy(distance, 8);
        System.out.printf("%s (%s) пробежала %d м со скоростью %d м/с.%n", getType(), name, distance, runSpeed);
    }

    @Override
    public int getRunSpeed() {
        return runSpeed;
    }

    @Override
    public void swim(int distance) {
        consumeEnergy(distance, 8);
        System.out.printf("%s (%s) проплыла %d м со скоростью %d м/с.%n", getType(), name, distance, swimSpeed);
    }

    @Override
    public int getSwimSpeed() {
        return swimSpeed;
    }

    @Override
    public void fly(int distance) {
        consumeEnergy(distance, 8);
        System.out.printf("%s (%s) пролетела %d м со скоростью %d м/с.%n", getType(), name, distance, flySpeed);
    }

    @Override
    public int getFlySpeed() {
        return flySpeed;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getEnergy() {
        return energy;
    }

    @Override
    public void restoreEnergy() {
        this.energy = 100;
    }

    @Override
    public void restoreEnergy(int amount) {
        this.energy = Math.min(100, this.energy + amount);
    }


    @Override
    public String getType() {
        return "Утка";
    }
}

class Competition {
    private final List<Participant> participants = new ArrayList<>();
    private final Map<Participant, Integer> leaderboard = new HashMap<>();
    private static int totalCompetitions = 0;

    public void addParticipant(Participant p) {
        participants.add(p);
        leaderboard.put(p, 0);
    }

    public static int getTotalCompetitions() {
        return totalCompetitions;
    }

    public void runCompetition() {
        System.out.println("=== НАЧАЛО СОРЕВНОВАНИЯ ===");
        List<Participant> active = new ArrayList<>(participants);
        List<Participant> disqualified = new ArrayList<>();

        for (Participant p : participants) {
            System.out.printf("%n--- Выступает: %s %s (Старт. энергия: %d) ---%n", p.getType(), p.getName(), p.getEnergy());

            if (!disqualified.contains(p)) {
                if (p instanceof Runnable) {
                    try {
                        ((Runnable) p).run(100);
                    } catch (IllegalStateException e) {
                        System.out.println("ОШИБКА (нехватка энергии): " + e.getMessage());
                        disqualified.add(p);
                        active.remove(p);
                    } catch (RuntimeException e) {
                        System.out.println("ОШИБКА (сбой): " + e.getMessage());
                        disqualified.add(p);
                        active.remove(p);
                    }
                } else {
                    System.out.printf("Участник %s пропускает бег (не умеет бегать).%n", p.getName());
                }
                printStatus(p);
            }

            if (!disqualified.contains(p)) {
                if (p instanceof Swimmable) {
                    try {
                        ((Swimmable) p).swim(100);
                    } catch (IllegalStateException e) {
                        System.out.println("ОШИБКА (нехватка энергии): " + e.getMessage());
                        disqualified.add(p);
                        active.remove(p);
                    } catch (RuntimeException e) {
                        System.out.println("ОШИБКА (сбой): " + e.getMessage());
                        disqualified.add(p);
                        active.remove(p);
                    }
                } else {
                    System.out.printf("Участник %s пропускает плавание (не умеет плавать).%n", p.getName());
                }
                printStatus(p);
            }

            if (!disqualified.contains(p)) {
                if (p instanceof Flyable) {
                    try {
                        ((Flyable) p).fly(100);
                    } catch (IllegalStateException e) {
                        System.out.println("ОШИБКА (нехватка энергии): " + e.getMessage());
                        disqualified.add(p);
                        active.remove(p);
                    } catch (RuntimeException e) {
                        System.out.println("ОШИБКА (сбой): " + e.getMessage());
                        disqualified.add(p);
                        active.remove(p);
                    }
                } else {
                    System.out.printf("Участник %s пропускает полёт (не умеет летать).%n", p.getName());
                }
                printStatus(p);
            }
        }

        System.out.println("\n=== ИТОГИ РАУНДА ===");
        active.sort(Comparator.comparingInt(Participant::getEnergy).reversed());

        if (active.isEmpty()) {
            System.out.println("Дошли до финиша: никто не дошёл.");
        } else {
            System.out.println("Дошли до финиша (места по остатку энергии):");
            int currentRank = 1;
            for (int i = 0; i < active.size(); i++) {
                Participant p = active.get(i);
                if (i > 0 && p.getEnergy() < active.get(i - 1).getEnergy()) {
                    currentRank = i + 1;
                }
                int points = Math.max(1, 4 - currentRank);
                leaderboard.put(p, leaderboard.get(p) + points);
                System.out.printf("  %d место: %s %s (энергия: %d) -> +%d очк.%n",
                        currentRank, p.getType(), p.getName(), p.getEnergy(), points);
            }
        }

        System.out.println("Дисквалифицированы (0 очков):");
        if (disqualified.isEmpty()) {
            System.out.println("  Нет дисквалифицированных.");
        } else {
            for (Participant p : disqualified) {
                System.out.printf("  - %s %s%n", p.getType(), p.getName());
            }
        }

        if (!active.isEmpty()) {
            int maxEnergy = active.get(0).getEnergy();
            List<String> roundWinners = new ArrayList<>();
            for (Participant p : active) {
                if (p.getEnergy() == maxEnergy) {
                    roundWinners.add(p.getType() + " " + p.getName());
                }
            }
            if (roundWinners.size() == 1) {
                System.out.printf("ПОБЕДИТЕЛЬ РАУНДА: %s с остатком энергии %d!%n",
                        roundWinners.get(0), maxEnergy);
            } else {
                System.out.printf("ПОБЕДИТЕЛИ РАУНДА (НИЧЬЯ): %s с остатком энергии %d!%n",
                        String.join(", ", roundWinners), maxEnergy);
            }
        } else {
            System.out.println("ПОБЕДИТЕЛЬ РАУНДА: Не определён.");
        }

        totalCompetitions++;
    }

    public void printOverallStandings() {
        System.out.println("==========================================");
        System.out.println("ОБЩИЙ ЗАЧЁТ ПО ИТОГАМ ВСЕХ РАУНДОВ");
        System.out.println("==========================================");

        List<Map.Entry<Participant, Integer>> sortedStandings = new ArrayList<>(leaderboard.entrySet());
        sortedStandings.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        int currentRank = 1;
        for (int i = 0; i < sortedStandings.size(); i++) {
            Participant p = sortedStandings.get(i).getKey();
            int totalPoints = sortedStandings.get(i).getValue();

            if (i > 0 && totalPoints < sortedStandings.get(i - 1).getValue()) {
                currentRank = i + 1;
            }

            System.out.printf("%d место. %s %s — %d очк. (финальная энергия: %d)%n",
                    currentRank, p.getType(), p.getName(), totalPoints, p.getEnergy());
        }

        if (!sortedStandings.isEmpty()) {
            int maxPoints = sortedStandings.get(0).getValue();
            if (maxPoints > 0) {
                List<String> champions = new ArrayList<>();
                for (Map.Entry<Participant, Integer> entry : sortedStandings) {
                    if (entry.getValue() == maxPoints) {
                        champions.add(entry.getKey().getType() + " " + entry.getKey().getName());
                    }
                }

                if (champions.size() == 1) {
                    System.out.printf("%nАБСОЛЮТНЫЙ ЧЕМПИОН СЕРИИ: %s (%d очк.)!%n",
                            champions.get(0), maxPoints);
                } else {
                    System.out.printf("%nАБСОЛЮТНЫЕ ЧЕМПИОНЫ СЕРИИ (НИЧЬЯ): %s (по %d очк.)!%n",
                            String.join(" и ", champions), maxPoints);
                }
            } else {
                System.out.println("\nАБСОЛЮТНЫЙ ЧЕМПИОН: Не выявлен (никто не набрал очков).");
            }
        }
    }

    private void printStatus(Participant p) {
        System.out.printf("   [Состояние] Имя: %s | Текущая энергия: %d%n", p.getName(), p.getEnergy());
    }
}


public class tur {
    public static void main(String[] args) {
        Random random = new Random();

        int robotEnergy = 100;
        int dogEnergy = 40 + random.nextInt(41);
        int duckEnergy = 30 + random.nextInt(21);

        Robot robot = new Robot("R2-D2", robotEnergy, 12, 5);
        Dog dog = new Dog("Рекс", dogEnergy, 15, 6);
        Duck duck = new Duck("Дональд", duckEnergy, 4, 8, 20);

        Competition competition = new Competition();
        competition.addParticipant(robot);
        competition.addParticipant(dog);
        competition.addParticipant(duck);

        int competitionsCount = 1 + random.nextInt(3);
        System.out.println("Запланировано соревнований: " + competitionsCount + "\n");

        for (int i = 1; i <= competitionsCount; i++) {
            System.out.println("==========================================");
            System.out.println("СОРЕВНОВАНИЕ №" + i);
            System.out.println("==========================================");

            if (i > 1) {
                System.out.println("--- Перерыв между раундами ---");
                Participant[] all = {robot, dog, duck};
                for (Participant p : all) {
                    int rest = 15 + random.nextInt(16);
                    p.restoreEnergy(rest);
                    System.out.printf("%s %s отдохнул (+%d энергии). Текущая энергия: %d%n",
                            p.getType(), p.getName(), rest, p.getEnergy());
                }
                System.out.println();
            }

            competition.runCompetition();
            System.out.println();
        }

        competition.printOverallStandings();

        System.out.println("\n=== ТЕСТ НЕПОДДЕРЖИВАЕМОГО ДЕЙСТВИЯ ===");
        Participant testDog = dog;
        try {
            if (testDog instanceof Flyable) {
                ((Flyable) testDog).fly(100);
            } else {
                throw new UnsupportedOperationException(
                        "Участник " + testDog.getName() + " не умеет выполнять действие: полёт."
                );
            }
        } catch (UnsupportedOperationException e) {
            System.out.println("Перехвачено исключение: " + e.getMessage());
        }

        System.out.println("\nВсего проведено соревнований: " + Competition.getTotalCompetitions());
    }
}



