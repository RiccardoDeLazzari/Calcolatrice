package levi.calcolatrice.model;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Stack;
import java.util.StringTokenizer;

public class Espressione {
    private String inputExpr;
    private ArrayList<Object> tokensList = new ArrayList<>();
    private ArrayList<Object> outputList = new ArrayList<>();

    public Espressione(String inputExpr) {
        this.inputExpr = inputExpr;
    }

    public ArrayList<Object> getOutputList() {
        return outputList;
    }

    public ArrayList<Object> getTokensList() {
        return tokensList;
    }

    public void scanner() {
        long numero = 0;
        boolean inLetturaNumero = false;
        for (char carattere : inputExpr.toCharArray()) {
            switch (carattere) {
                case ' ':
                    // ignora spazi
                    break;
                case '(':
                    // chiudi eventuale numero in corso
                    if (inLetturaNumero) {
                        tokensList.add(numero);
                        numero = 0;
                        inLetturaNumero = false;
                    }
                    tokensList.add(Parentesi.PARENTESI_APERTA);
                    break;
                case ')':
                    if (inLetturaNumero) {
                        tokensList.add(numero);
                        numero = 0;
                        inLetturaNumero = false;
                    }
                    tokensList.add(Parentesi.PARENTESI_CHIUSA);
                    break;
                case '+':
                    if (inLetturaNumero) {
                        tokensList.add(numero);
                        numero = 0;
                        inLetturaNumero = false;
                    }
                    tokensList.add(Operatore.ADD);
                    break;
                case '-':
                    if (inLetturaNumero) {
                        tokensList.add(numero);
                        numero = 0;
                        inLetturaNumero = false;
                    }
                    tokensList.add(Operatore.SUB);
                    break;
                case '*':
                    if (inLetturaNumero) {
                        tokensList.add(numero);
                        numero = 0;
                        inLetturaNumero = false;
                    }
                    tokensList.add(Operatore.MULT);
                    break;
                case '/':
                    if (inLetturaNumero) {
                        tokensList.add(numero);
                        numero = 0;
                        inLetturaNumero = false;
                    }
                    tokensList.add(Operatore.DIV);
                    break;
                case '^':
                    if (inLetturaNumero) {
                        tokensList.add(numero);
                        numero = 0;
                        inLetturaNumero = false;
                    }
                    tokensList.add(Operatore.POW);
                    break;
                // numeri
                case '0','1','2','3','4','5','6','7','8','9':
                    inLetturaNumero = true;
                    numero = numero * 10 + (carattere - '0');
                    break;
                default:
                    throw new IllegalArgumentException("Carattere non valido: " + carattere);
            }
        }

        // chiudi eventuale numero finale
        if (inLetturaNumero) {
            tokensList.add(numero);
        }
    }

    public ArrayList<Object> shuntingYard() throws ErrorExecption {
        Stack<Object> operatorStack = new Stack<>();
        ArrayList<Object> tokens = new ArrayList<>();
        tokens.addAll(tokensList);

        // While there are tokens to be read
        while (!tokens.isEmpty()) {
            Object token = tokens.remove(0);
            if (token instanceof Frazione || token instanceof Long) {
                outputList.add(token);
                continue;
            }
            if (token instanceof Operatore) {
                Operatore current = (Operatore) token;
                while (!operatorStack.isEmpty() && operatorStack.peek() instanceof Operatore) {
                    Operatore top = (Operatore) operatorStack.peek();
                    boolean greaterPrecedence = top.getprecedenza() > current.getprecedenza();//controlla la precendeza
                    boolean equalAndLeftAssoc = top.getprecedenza() == current.getprecedenza() && top.isLeft();//condizione per verificare se si legge da sinistra
                    if (greaterPrecedence || equalAndLeftAssoc) {
                        outputList.add(operatorStack.pop());
                    } else {
                        break;
                    }
                }
                operatorStack.push(token);
                continue;
            }
            if (token == Parentesi.PARENTESI_APERTA) {
                operatorStack.push(token);
                continue;
            }
            if (token == Parentesi.PARENTESI_CHIUSA) {
                while (!operatorStack.isEmpty() &&
                        operatorStack.peek() != Parentesi.PARENTESI_APERTA) {
                    outputList.add(operatorStack.pop());
                }
                if (operatorStack.isEmpty()) {
                    throw new ErrorExecption("Parentesi non bilanciate: manca '('");
                }
                operatorStack.pop(); // rimuove la parentesi aperta
            }
        }
        while (!operatorStack.isEmpty()) {
            Object top = operatorStack.pop();
            if (top instanceof Parentesi) {
                throw new ErrorExecption("Parentesi non bilanciate");
            }
            outputList.add(top);
        }
        return outputList;
    }

    public Frazione valutaShauntigYard() throws Exception {
        Stack<Frazione> stack = new Stack<>();

        for (Object oggetti : outputList) {

            if (oggetti instanceof Long) {
                stack.push(new Frazione((Long) oggetti, 1));
                continue;
            }

            if (oggetti instanceof Frazione) {
                stack.push((Frazione) oggetti);
                continue;
            }

            if (oggetti instanceof Operatore) {
                Operatore op = (Operatore) oggetti;

                if (stack.size() < 2) {
                    throw new ErrorExecption("Espressione non valida");
                }

                Frazione f2 = stack.pop(); // secondo operando
                Frazione f1 = stack.pop(); // primo operando

                Frazione risultato = switch (op) {
                    case ADD -> f1.add(f2);
                    case SUB -> f1.sub(f2);
                    case DIV -> f1.div(f2);
                    case MULT -> f1.mult(f2);
                    case POW -> f1.pow(f2);
                };

                stack.push(risultato);
            }
        }

        if (stack.size() != 1) {
            throw new ErrorExecption("Errore nel calcolo");
        }

        return stack.pop();
    }

}
