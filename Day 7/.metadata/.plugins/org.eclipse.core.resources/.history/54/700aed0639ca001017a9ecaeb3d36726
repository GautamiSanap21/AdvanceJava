package com.demo.tags;

import java.io.IOException;

import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.TagSupport;

public class CalculateTagHandler extends TagSupport {
	private int num1, num2;
	private String btn;

	public String getBtn() {
		return btn;
	}

	public void setBtn(String btn) {
		this.btn = btn;
	}

	public int getNum1() {
		return num1;
	}

	public void setNum1(int num1) {
		this.num1 = num1;
	}

	public int getNum2() {
		return num2;
	}

	public void setNum2(int num2) {
		this.num2 = num2;
	}

	public int doStartTag() {
		return EVAL_BODY_INCLUDE;
	}

	public int doEndTag() {
		JspWriter out = pageContext.getOut();
		try {
			if (btn.equals("add")) {
				out.println("Addition of " + num1 + " and " + num2);
				out.println("Addition :" + (num1 + num2));
			} else if (btn.equals("subtract")) {
				out.println("Subtraction of " + num1 + " and " + num2);
				out.println("Subtraction :" + (num1 - num2));
			} else if (btn.equals("multiply")) {
				out.println("Multiplication of " + num1 + " and " + num2);
				out.println("Multiplication :" + (num1 * num2));
			} else if (btn.equals("division")) {
				out.println("Division of " + num1 + " and " + num2);
				out.println("Division :" + (num1 / num2));
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		return EVAL_PAGE;
	}
}
