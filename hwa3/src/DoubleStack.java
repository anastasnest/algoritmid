import java.util.*;

/** Stack manipulation.
 * @since 1.8
 * trim() - https://www.w3schools.com/java/ref_string_trim.asp
 * Checking for double - try-catch NumberFormatException - https://stackoverflow.com/questions/3543729/how-to-check-that-a-string-is-parseable-to-a-double
 * Regex \\s+ - https://docs.vultr.com/java/examples/remove-all-whitespaces-from-a-string
 * recognising specific exception - ChatGPT
 */
public class DoubleStack {
    private LinkedList<Double> stack;

    public static void main (String[] argum) {
        //finished
    }

    DoubleStack() {
        stack = new LinkedList<>();
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        DoubleStack clone = new DoubleStack();
        clone.stack = new LinkedList<>(this.stack);
        return clone;
    }

    public boolean stEmpty() {
        return stack.isEmpty();
    }

    public void push (double a) {
        stack.add(a);
    }

    public double pop() {
        if (stEmpty()) {
            throw new IndexOutOfBoundsException("Empty expression");
        }
        return stack.removeLast();
    }

    public void op (String s) {
        if (stack.size() < 2) {
            throw new RuntimeException("Operation \"" + s + "\" requires two numbers");
        }

        double a = pop();
        double b = pop();
        double result;

        switch (s) {
            case "+":
                result = b + a;
                break;
            case "-":
                result = b - a;
                break;
            case "*":
                result = b * a;
                break;
            case "/":
                if (a == 0.0) {
                    throw new RuntimeException("Operation \"" + s + "\" cannot have 0 as a divisor.");
                }
                result = b / a;
                break;
            default:
                throw new RuntimeException("\"" + s + "\" is an illegal operator. Expected one of the following: \"+\", \"-\", \"*\", \"/\".");
        }
        push(result);
    }
  
    public double tos() {
        if (stack.isEmpty()) {
            throw new RuntimeException("Empty expression");
        }
        return stack.getLast();
    }

    @Override
    public boolean equals (Object o) {
        if (!(o instanceof DoubleStack)) {
            return false;
        }
        DoubleStack otherStack = (DoubleStack) o;
        return this.stack.equals(otherStack.stack);
   }

    @Override
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("[");
        if  (!stack.isEmpty()) {
            sb.append(stack.getFirst());
            for (int i = 1; i < stack.size(); i++) {
                sb.append(", ");
                sb.append(stack.get(i));
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static double interpret (String pol) {
        if (pol == null || pol.trim().isEmpty()) {
            throw new RuntimeException("Empty expression");
        }

        DoubleStack newStack = new DoubleStack();
        String[] parts = pol.trim().split("\\s+");
        for (String part : parts) {

            if ("+-*/".contains(part)) {
                try {
                    newStack.op(part);
                    continue;
                } catch (RuntimeException e) {
                    if (e.getMessage().contains("requires")) {
                        throw new  RuntimeException("Expression \"" + pol + "\" contains too few numbers.");
                    } else {
                        throw e;
                    }
                }
            }
            try {
                double current = Double.parseDouble(part);
                newStack.push(current);
            } catch (NumberFormatException e) {
                throw new RuntimeException("Expression \"" + pol + "\" contains an illegal symbol " + part);
            }
            /*
            switch (arg) {
                        case "DROP":
                            if(sdn.size() >= 1) {
                                sdn.pop();
                                break;
                            } else {
                            throw new RuntimeException("Expression \"" + pol + "\" contains too few numbers.");
                            }
                        case "DUP":
                            if(sdn.size() >= 1) {
                                Double temp = sdn.pop();
                                sdn.push(temp);
                                sdn.push(temp);
                                break;
                            } else {
                            throw new RuntimeException("Expression \"" + pol + "\" contains too few numbers.");
                            }
                        case "ROT":
                            if(sdn.size() >= 3) {
                                Double temp1 = sdn.pop();
                                Double temp2 = sdn.pop();
                                Double temp3 = sdn.pop();
                                sdn.push(temp2);
                                sdn.push(temp1);
                                sdn.push(temp3);
                                break;
                            } else {
                            throw new RuntimeException("Expression \"" + pol + "\" contains too few numbers.");
                            }
                        case "SWAP":
                            if (sdn.size() >= 2) {
                                Double temp1 = sdn.pop();
                                Double temp2 = sdn.pop();
                                sdn.push(temp1);
                                sdn.push(temp2);
                                break;
                            } else {
                            throw new RuntimeException("Expression \"" + pol + "\" contains too few numbers.");
                            }
            */

        }
        if (newStack.stack.size() > 1) {
            throw new RuntimeException("Expression \"" + pol + "\" contains too many numbers.");
        }
        return newStack.pop();
    }

}

