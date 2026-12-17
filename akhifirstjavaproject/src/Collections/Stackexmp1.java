package Collections;

import java.util.Stack;

public class Stackexmp1 {

	public static void main(String[] args) {
		boolean valid = true;
		Stack<Character> brackets = new Stack<>();
		String sym = "{[()]}";

		for (int i = 0; i < sym.length(); i++) {

			char ch = sym.charAt(i);
			if (ch == '(' || ch == '{' || ch == '[') {
				brackets.push(ch);
			} else if (ch == ')' || ch == '}' || ch == ']') {
				if (brackets.isEmpty()) {
					valid = false;
					break;
				}
				char top = brackets.pop();
				if (ch == ')' && top  != '('|| ch == '}'&& top != '{' || ch==']'&& top != '[') {
					valid = false;
					break;
				}
			}

		}
		if (!brackets.isEmpty()) {
			valid=false;
		}

		System.out.println(valid);
	}

}
