package NFA;

import java.util.*;

public class NFA {
    private static Map<Integer, Map<Character, Set<Integer>>> transitions = new HashMap<>();
    private static Set<Integer> acceptingStates = new HashSet<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();

        buildNFA();

        Set<Integer> currentStates = new HashSet<>();
        currentStates.add(0);

        for (char symbol : input.toCharArray()) {
            currentStates = move(currentStates, symbol);
        }

        boolean accepted = false;
        for (int state : currentStates) {
            if (acceptingStates.contains(state)) {
                accepted = true;
                break;
            }
        }

        if (accepted) {
            System.out.println("Accepted");
        } else {
            System.out.println("Rejected");
        }

        scanner.close();
    }

    private static void buildNFA() {
        for (int i = 0; i <= 2; i++) {
            transitions.put(i, new HashMap<>());
        }

        transitions.get(0).put('a', new HashSet<>(Arrays.asList(0, 1)));
        transitions.get(0).put('b', new HashSet<>(Arrays.asList(0)));
        transitions.get(1).put('a', new HashSet<>(Arrays.asList(1)));
        transitions.get(1).put('b', new HashSet<>(Arrays.asList(2)));
        transitions.get(2).put('a', new HashSet<>(Arrays.asList(2)));
        transitions.get(2).put('b', new HashSet<>(Arrays.asList(2)));

        acceptingStates.add(2);
    }

    private static Set<Integer> move(Set<Integer> currentStates, char symbol) {
        Set<Integer> nextStates = new HashSet<>();
        for (int state : currentStates) {
            Map<Character, Set<Integer>> map = transitions.get(state);
            if (map.containsKey(symbol)) {
                nextStates.addAll(map.get(symbol));
            }
        }
        return nextStates;
    }
}

