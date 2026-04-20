package com.leadwinner.gpms_upsida.utils.calculatorinputview.activities;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import android.text.TextUtils;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.fragments.CalculatorHelp;
import com.leadwinner.gpms_upsida.utils.Utils;


public class ScientificCalNew extends AppCompatActivity implements View.OnClickListener, Toolbar.OnMenuItemClickListener {

    private Button btnResult;
    public static final int REQUEST_RESULT_SUCCESSFUL = 2;
    public static final String TITLE_ACTIVITY = "title_activity";
    public static final String PARENT_ACTIVITY = "parent_activity";
    private TextView screenAns;
    private TextView screenMath;
    public static final String RESULT = "result_calculator";
    public static final String EXPRESSION = "expression_calculator";
    private StringBuilder textMath = new StringBuilder("");
    private StringBuilder textAns = new StringBuilder("0");
    private StringBuilder screenTextMath = new StringBuilder("");
    //char mask = ' ';
    private int checkSubmit = 0;
    private boolean isSubmit = false;
    public static final String VALUE = "value_calculator";

    private static final String ZERO = "0";
    private String expression = "";
    private Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.scientific_calcy);

        //Control
        screenAns = (TextView) findViewById(R.id.txtResult);
        screenMath = (TextView) findViewById(R.id.txtCal);
        init();
        String value = TextUtils.isEmpty(getIntent().getStringExtra(VALUE)) ? ZERO : getIntent().getStringExtra(VALUE);
        getSupportActionBar().hide();
        toolbar = (Toolbar) findViewById(R.id.toolbar);

        screenAns.setText(value);
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);

        String result = screenAns.getText().toString();
        String cal = screenMath.getText().toString();
        setContentView(R.layout.scientific_calcy);
        screenAns = (TextView) findViewById(R.id.txtResult);
        screenMath = (TextView) findViewById(R.id.txtCal);
        // set username
        if(result!=null) {
            screenAns.setText(result);
        }
        if(cal!=null) {
            screenMath.setText(cal);
        }
        init();
    }

    private void init() {


        Button btnZero = (Button) findViewById(R.id.btnZero);
        btnZero.setOnClickListener(this);

        Button btnOne = (Button) findViewById(R.id.btnOne);
        btnOne.setOnClickListener(this);

        Button btnTwo = (Button) findViewById(R.id.btnTwo);
        btnTwo.setOnClickListener(this);

        Button btnThree = (Button) findViewById(R.id.btnThree);
        btnThree.setOnClickListener(this);

        Button btnFour = (Button) findViewById(R.id.btnFour);
        btnFour.setOnClickListener(this);

        Button btnFive = (Button) findViewById(R.id.btnFive);
        btnFive.setOnClickListener(this);


        Button btnSix = (Button) findViewById(R.id.btnSix);
        btnSix.setOnClickListener(this);

        Button btnSeven = (Button) findViewById(R.id.btnSeven);
        btnSeven.setOnClickListener(this);

        Button btnEight = (Button) findViewById(R.id.btnEight);
        btnEight.setOnClickListener(this);

        Button btnNine = (Button) findViewById(R.id.btnNine);
        btnNine.setOnClickListener(this);

        Button btnSin = (Button) findViewById(R.id.btnSin);
        btnSin.setOnClickListener(this);

        Button btnCos = (Button) findViewById(R.id.btnCos);
        btnCos.setOnClickListener(this);


        Button btnTan = (Button) findViewById(R.id.btnTan);
        btnTan.setOnClickListener(this);

        // btnFactorial  = (Button)findViewById(R.id.btnFactorial);
        // btnFactorial.setOnClickListener(this);

        Button btnPow = (Button) findViewById(R.id.btnPow);
        btnPow.setOnClickListener(this);


        Button btnClear = (Button) findViewById(R.id.btnClear);
        btnClear.setOnClickListener(this);


        Button btnBackSpace = (Button) findViewById(R.id.btnBack);
        btnBackSpace.setOnClickListener(this);

        Button btnBracketsClose = (Button) findViewById(R.id.btnBrackketsClose);
        btnBracketsClose.setOnClickListener(this);

        Button btnBracketsOpen = (Button) findViewById(R.id.btnBracketsOpen);
        btnBracketsOpen.setOnClickListener(this);

        Button btnSquare = (Button) findViewById(R.id.btnSquared);
        btnSquare.setOnClickListener(this);

        Button btnDot = (Button) findViewById(R.id.btnDot);
        btnDot.setOnClickListener(this);

        Button btnPi = (Button) findViewById(R.id.btnPi);
        btnPi.setOnClickListener(this);


        Button btnDiv = (Button) findViewById(R.id.btnDiv);
        btnDiv.setOnClickListener(this);


        Button btnMod = (Button) findViewById(R.id.btnMod);
        btnMod.setOnClickListener(this);


        Button btnMulti = (Button) findViewById(R.id.btnMulti);
        btnMulti.setOnClickListener(this);


        Button btnInverse = (Button) findViewById(R.id.btnInverse);
        btnInverse.setOnClickListener(this);

        Button btnMinus = (Button) findViewById(R.id.btnMinus);
        btnMinus.setOnClickListener(this);


        Button btnAdd = (Button) findViewById(R.id.btnAdd);
        btnAdd.setOnClickListener(this);


        btnResult = (Button) findViewById(R.id.btnResult);
        btnResult.setOnClickListener(this);

    }


    private void error() {
        screenAns.setText("Bad Expression");
        textAns = textMath = screenTextMath = new StringBuilder("");
    }

    private double roundTwoDecimals(double d) {
        double finalValue = Math.round(d * 100.000) / 100.000;
        Log.w("aaa", finalValue + "");

        return finalValue;
    }

    private void submit(String[] elementMath) {
        if (isSubmit) {
            if (screenAns.getText().toString().equals("Bad Expression")) {
                Toast.makeText(ScientificCalNew.this, getString(R.string.expression_error), Toast.LENGTH_SHORT).show();
            } else if (expression.isEmpty() || expression.equals("")) {
                Toast.makeText(ScientificCalNew.this, getString(R.string.cannot_proceed), Toast.LENGTH_SHORT).show();

            } else {
                String result = screenAns.getText().toString();
                if (result.contains("π")) {
                    result = result.replace("π", "3.141");
                }
                if (result.contains("E")) {
                    Toast.makeText(ScientificCalNew.this, getString(R.string.expression_error_limit), Toast.LENGTH_SHORT).show();
                } else {
                    Intent resultIntent = new Intent();
                    resultIntent.putExtra(RESULT, result.replace(",", ""));
                    resultIntent.putExtra(EXPRESSION, expression);

                    setResult(REQUEST_RESULT_SUCCESSFUL, resultIntent);
                    finish();
                }
            }
        } else {
            btnResult.setText(">");
            InfixToPostfix ITP = new InfixToPostfix();
            if (textMath.length() > 0) {
                try {
                    if (!ITP.check_error)
                        elementMath = ITP.processString(textMath.toString());        //	split expression to element
                    if (!ITP.check_error)
                        elementMath = ITP.postfix(elementMath);        // 	format elements to postfix
                    if (!ITP.check_error)
                        textAns = new StringBuilder(ITP.valueMath(elementMath));        // get result
                    try {
                        textAns = new StringBuilder(String.valueOf(roundTwoDecimals(Double.parseDouble(String.valueOf(textAns)))));
                        Log.w("aaa", textAns.toString());
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }

                    screenAns.setText(textAns);
                    expression = screenMath.getText().toString();
                 //   screenTextMath = new StringBuilder();
                  //  textMath = new StringBuilder();
                  //  checkSubmit = 1;

                } catch (Exception e) {
                    error();
                }
                if (ITP.check_error) error();
            }
        }

    }

    private void clearSubmit() {
        btnResult.setText("=");
        isSubmit = false;
    }

    @Override
    public void onClick(View view) {
        int id = view.getId();
        String elementMath[] = null;


        if (id == R.id.btnZero) {
            clearSubmit();
            if (screenTextMath.length() < 48) {    //if length < 48
                if (checkSubmit == 1) {
                    screenTextMath = new StringBuilder("");
                    textMath = new StringBuilder("");
                    checkSubmit = 0;
                }
                textMath.append("0");
                screenTextMath.append("0");
            }
            screenMath.setText(screenTextMath);
        } else if (id == R.id.btnOne) {
            clearSubmit();
            if (screenTextMath.length() < 48) {    //if length < 48
                if (checkSubmit == 1) {
                    screenTextMath = new StringBuilder("");
                    textMath = new StringBuilder("");
                    checkSubmit = 0;
                }
                textMath.append("1");
                screenTextMath.append("1");
            }
            screenMath.setText(screenTextMath);
        } else if (id == R.id.btnTwo) {
            clearSubmit();
            if (screenTextMath.length() < 48) {    //if length < 48
                if (checkSubmit == 1) {
                    screenTextMath = new StringBuilder("");
                    textMath = new StringBuilder("");
                    checkSubmit = 0;
                }
                textMath.append("2");
                screenTextMath.append("2");
            }
            screenMath.setText(screenTextMath);
        } else if (id == R.id.btnThree) {
            clearSubmit();
            if (screenTextMath.length() < 48) {    //if length < 48
                if (checkSubmit == 1) {
                    screenTextMath = new StringBuilder("");
                    textMath = new StringBuilder("");
                    checkSubmit = 0;
                }
                textMath.append("3");
                screenTextMath.append("3");
            }

            screenMath.setText(screenTextMath);
        } else if (id == R.id.btnFour) {
            clearSubmit();
            if (screenTextMath.length() < 48) {    //if length < 48
                if (checkSubmit == 1) {
                    screenTextMath = new StringBuilder("");
                    textMath = new StringBuilder("");
                    checkSubmit = 0;
                }
                textMath.append("4");
                screenTextMath.append("4");
            }
            screenMath.setText(screenTextMath);
        } else if (id == R.id.btnFive) {
            clearSubmit();
            if (screenTextMath.length() < 48) {    //if length < 48
                if (checkSubmit == 1) {
                    screenTextMath = new StringBuilder("");
                    textMath = new StringBuilder("");
                    checkSubmit = 0;
                }
                textMath.append("5");
                screenTextMath.append("5");
            }
            screenMath.setText(screenTextMath.toString());
        } else if (id == R.id.btnSix) {
            clearSubmit();
            if (screenTextMath.length() < 48) {    //if length < 48
                if (checkSubmit == 1) {
                    screenTextMath = new StringBuilder("");
                    textMath = new StringBuilder("");
                    checkSubmit = 0;
                }
                textMath.append("6");
                screenTextMath.append("6");
            }
            screenMath.setText(screenTextMath);
        } else if (id == R.id.btnSeven) {
            clearSubmit();
            if (screenTextMath.length() < 48) {    //if length < 48
                if (checkSubmit == 1) {
                    screenTextMath = new StringBuilder("");
                    textMath = new StringBuilder("");
                    checkSubmit = 0;
                }
                textMath.append("7");
                screenTextMath.append("7");
            }
            screenMath.setText(screenTextMath);
        } else if (id == R.id.btnEight) {
            clearSubmit();
            if (screenTextMath.length() < 48) {    //if length < 48
                if (checkSubmit == 1) {
                    screenTextMath = new StringBuilder("");
                    textMath = new StringBuilder("");
                    checkSubmit = 0;
                }
                textMath.append("8");
                screenTextMath.append("8");
            }
            screenMath.setText(screenTextMath);
        } else if (id == R.id.btnNine) {
            clearSubmit();
            if (screenTextMath.length() < 48) {    //if length < 48
                if (checkSubmit == 1) {
                    screenTextMath = new StringBuilder("");
                    textMath = new StringBuilder("");
                    checkSubmit = 0;
                }
                textMath.append("9");
                screenTextMath.append("9");
            }
            screenMath.setText(screenTextMath);
        } else if (id == R.id.btnDot) {
            clearSubmit();
            if (screenTextMath.length() < 48) {    //if length < 48
                if (checkSubmit == 1) {
                    screenTextMath = new StringBuilder("");
                    textMath = new StringBuilder("");
                    checkSubmit = 0;
                }
                textMath.append(".");
                screenTextMath.append(".");
            }
            screenMath.setText(screenTextMath);
        } else if (id == R.id.btnPi) {
            clearSubmit();
            if (screenTextMath.length() < 48) {    //if length < 48
                if (checkSubmit == 1) {
                    screenTextMath = new StringBuilder("");
                    textMath = new StringBuilder("");
                    checkSubmit = 0;
                }
                textMath.append("π");
                screenTextMath.append("π");
            }
            screenMath.setText(screenTextMath);
        } else if (id == R.id.btnAdd) {
            clearSubmit();
            if (screenTextMath.length() < 48) {    //if length < 48
                if (checkSubmit == 1) {
                    screenTextMath = new StringBuilder("");
                    textMath = new StringBuilder("");
                    checkSubmit = 0;
                }
                textMath.append("+");
                screenTextMath.append("+");
                validateLastOperator(textMath);
                validateLastOperator(screenTextMath);
            }
            screenMath.setText(screenTextMath);
        } else if (id == R.id.btnMinus) {
            clearSubmit();
            if (screenTextMath.length() < 48) {    //if length < 48
                if (checkSubmit == 1) {
                    screenTextMath = new StringBuilder("");
                    textMath = new StringBuilder("");
                    checkSubmit = 0;
                }
                textMath.append("-");
                screenTextMath.append("-");
                validateLastOperator(textMath);
                validateLastOperator(screenTextMath);
            }
            screenMath.setText(screenTextMath);
        } else if (id == R.id.btnMulti) {
            clearSubmit();
            if (screenTextMath.length() < 48) {    //if length < 48
                if (checkSubmit == 1) {
                    screenTextMath = new StringBuilder("");
                    textMath = new StringBuilder("");
                    checkSubmit = 0;
                }
                textMath.append("*");
                screenTextMath.append("*");
                validateLastOperator(textMath);
                validateLastOperator(screenTextMath);
            }
            screenMath.setText(screenTextMath);
        } else if (id == R.id.btnDiv) {
            clearSubmit();
            if (screenTextMath.length() < 48) {    //if length < 48
                if (checkSubmit == 1) {
                    screenTextMath = new StringBuilder("");
                    textMath = new StringBuilder("");
                    checkSubmit = 0;
                }
                textMath.append("/");
                screenTextMath.append("/");
                validateLastOperator(textMath);
                validateLastOperator(screenTextMath);
            }
            screenMath.setText(screenTextMath);
        } else if (id == R.id.btnPow) {
            clearSubmit();
            if (screenTextMath.length() < 48) {    //if length < 48
                if (checkSubmit == 1) {
                    screenTextMath = new StringBuilder("");
                    textMath = new StringBuilder("");
                    checkSubmit = 0;
                }
                textMath.append("^(");
                screenTextMath.append("^(");
            }
            screenMath.setText(screenTextMath);
        } else if (id == R.id.btnSquared) {
            clearSubmit();
            if (screenTextMath.length() < 48) {    //if length < 48
                if (checkSubmit == 1) {
                    screenTextMath = new StringBuilder("");
                    textMath = new StringBuilder("");
                    checkSubmit = 0;
                }
                textMath.append("@");
                screenTextMath.append("√");
            }
            screenMath.setText(screenTextMath);
        } else if (id == R.id.btnSin) {
            clearSubmit();
            if (screenTextMath.length() < 48) {    //if length < 48
                if (checkSubmit == 1) {
                    screenTextMath = new StringBuilder("");
                    textMath = new StringBuilder("");
                    checkSubmit = 0;
                }
                textMath.append("s(");
                screenTextMath.append("Sin(");
            }
            screenMath.setText(screenTextMath);
        } else if (id == R.id.btnCos) {
            clearSubmit();
            if (screenTextMath.length() < 48) {    //if length < 48
                if (checkSubmit == 1) {
                    screenTextMath = new StringBuilder("");
                    textMath = new StringBuilder("");
                    checkSubmit = 0;
                }
                textMath.append("c(");
                screenTextMath.append("Cos(");
            }
            screenMath.setText(screenTextMath);
        } else if (id == R.id.btnTan) {
            clearSubmit();
            if (screenTextMath.length() < 48) {    //if length < 48
                if (checkSubmit == 1) {
                    screenTextMath = new StringBuilder("");
                    textMath = new StringBuilder("");
                    checkSubmit = 0;
                }
                textMath.append("t(");
                screenTextMath.append("Tan(");
            }
            screenMath.setText(screenTextMath);
        } else if (id == R.id.btnBracketsOpen) {
            clearSubmit();
            if (screenTextMath.length() < 48) {    //if length < 48
                if (checkSubmit == 1) {
                    screenTextMath = new StringBuilder("");
                    textMath = new StringBuilder("");
                    checkSubmit = 0;
                }
                textMath.append("(");
                screenTextMath.append("(");
            }
            screenMath.setText(screenTextMath);
        } else if (id == R.id.btnBrackketsClose) {
            clearSubmit();
            if (screenTextMath.length() < 48) {    //if length < 48
                if (checkSubmit == 1) {
                    screenTextMath = new StringBuilder("");
                    textMath = new StringBuilder("");
                    checkSubmit = 0;
                }
                textMath.append(")");
                screenTextMath.append(")");
            }
            screenMath.setText(screenTextMath);
        }

        //==========================================================
        else if (id == R.id.btnMod) {
            if (screenTextMath.length() == 0) screenTextMath = new StringBuilder("0");
            screenTextMath = new StringBuilder("(" + screenTextMath + ")%");
            screenMath.setText(textAns + "/100");
            if (checkSubmit == 0) submit(elementMath);
            textMath = new StringBuilder(textAns + "/100");
            isSubmit = false;
            submit(elementMath);
            //   isSubmit = true;

        } else if (id == R.id.btnInverse) {
            if (screenTextMath.length() == 0) screenTextMath = new StringBuilder("0");
            screenTextMath = new StringBuilder("1/(" + screenTextMath + ")");

            if (checkSubmit == 0) submit(elementMath);
            textMath = new StringBuilder("1/" + textAns);
            screenMath.setText("1/" + textAns);
            isSubmit = false;
            submit(elementMath);
            //   isSubmit = true;

        } else if (id == R.id.btnResult) {
            submit(elementMath);
            isSubmit = true;
        } else if (id == R.id.btnClear) {
            clearSubmit();
            textMath = new StringBuilder("");
            screenTextMath = new StringBuilder("");
            textAns = new StringBuilder("0");
            screenAns.setText(textAns);
            screenMath.setText("|");
        } else if (id == R.id.btnBack) {
            try {
                if (screenMath.length() > 0) {
                    char c = textMath.charAt(textMath.length() - 1);
                    if (textMath.length() > 1 && c == '(' && textMath.charAt(textMath.length() - 2) == '^') {
                        screenTextMath = new StringBuilder(screenTextMath.substring(0, screenTextMath.length() - 2));
                        textMath = new StringBuilder(textMath.substring(0, textMath.length() - 2));
                    } else if (textMath.length() > 1 && c == '(' && (textMath.charAt(textMath.length() - 2) == 's' || textMath.charAt(textMath.length() - 2) == 'c' || textMath.charAt(textMath.length() - 2) == 't')) {
                        textMath = new StringBuilder(textMath.substring(0, textMath.length() - 2));
                        screenTextMath = new StringBuilder(screenTextMath.substring(0, screenTextMath.length() - 4));
                    } else {
                        textMath = new StringBuilder(textMath.substring(0, textMath.length() - 1));
                        screenTextMath = new StringBuilder(screenTextMath.substring(0, screenTextMath.length() - 1));
                    }
                }
                screenMath.setText(screenTextMath);
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
                textMath = new StringBuilder("");
                screenTextMath = new StringBuilder("");
                textAns = new StringBuilder("0");
                screenAns.setText(textAns);
                screenMath.setText("|");
            }
            clearSubmit();
        }

    }

    @Override
    public void onStart() {

        toolbar.inflateMenu(R.menu.calculator_help_menu);
        toolbar.setOnMenuItemClickListener(this);

        super.onStart();

    }

    @Override
    public boolean onMenuItemClick(MenuItem item) {
        switch (item.getItemId()) {
            case R.id.info:
                Intent i = new Intent(ScientificCalNew.this, CalculatorHelp.class);
                startActivity(i);
                break;

        }
        return false;
    }
    @Override
    public void onStop() {
        toolbar.getMenu().clear();
        super.onStop();
    }
    private StringBuilder validateLastOperator(StringBuilder textMath) {

        try {
                if ((textMath.toString().charAt(textMath.length() - 2) == '+')||
                (textMath.toString().charAt(textMath.length() - 2) == '-')||
                (textMath.toString().charAt(textMath.length() - 2) == '*')||
                (textMath.toString().charAt(textMath.length() - 2) == '/')) {
            textMath.deleteCharAt(textMath.length() - 2);
        }
        }catch (Exception e){
            Log.w(getString(R.string.exception), "" + e);

        }
        return textMath;
    }
}
