package com.adobe.marketing.mobile.rulesengine;

import com.adobe.marketing.mobile.rulesengine.RulesResult;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes9.dex */
public class ConditionEvaluator implements Evaluating {
    private static final String OPERATOR_CONTAINS = "contains";
    private static final String OPERATOR_ENDS_WITH = "endsWith";
    private static final String OPERATOR_EQUALS = "equals";
    private static final String OPERATOR_EXISTS = "exists";
    private static final String OPERATOR_GREATER_THAN = "greaterThan";
    private static final String OPERATOR_GREATER_THAN_OR_EQUALS = "greaterEqual";
    private static final String OPERATOR_LESS_THAN = "lessThan";
    private static final String OPERATOR_LESS_THAN_OR_EQUALS = "lessEqual";
    private static final String OPERATOR_NOT_CONTAINS = "notContains";
    private static final String OPERATOR_NOT_EQUALS = "notEquals";
    private static final String OPERATOR_NOT_EXISTS = "notExist";
    private static final String OPERATOR_STARTS_WITH = "startsWith";
    private final Option option;

    public enum Option {
        DEFAULT,
        CASE_INSENSITIVE
    }

    private boolean exists(Object obj) {
        return obj != null;
    }

    private boolean notExists(Object obj) {
        return obj == null;
    }

    public ConditionEvaluator(Option option) {
        this.option = option;
    }

    public ConditionEvaluator() {
        this.option = Option.DEFAULT;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0074  */
    @Override // com.adobe.marketing.mobile.rulesengine.Evaluating
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <A, B> com.adobe.marketing.mobile.rulesengine.RulesResult evaluate(A r4, java.lang.String r5, B r6) {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adobe.marketing.mobile.rulesengine.ConditionEvaluator.evaluate(java.lang.Object, java.lang.String, java.lang.Object):com.adobe.marketing.mobile.rulesengine.RulesResult");
    }

    @Override // com.adobe.marketing.mobile.rulesengine.Evaluating
    public <A> RulesResult evaluate(String str, A a) {
        boolean zExists;
        str.hashCode();
        if (str.equals(OPERATOR_EXISTS)) {
            zExists = exists(a);
        } else if (str.equals(OPERATOR_NOT_EXISTS)) {
            zExists = notExists(a);
        } else {
            return new RulesResult(RulesResult.FailureType.MISSING_OPERATOR, String.format("Operator is invalid \"%s\"", str));
        }
        if (zExists) {
            return RulesResult.SUCCESS;
        }
        return new RulesResult(RulesResult.FailureType.CONDITION_FAILED, String.format("Condition not matched for operation \"%s\"", str));
    }

    private boolean checkEqual(Object obj, Object obj2) {
        if ((obj instanceof String) && (obj2 instanceof String) && this.option == Option.CASE_INSENSITIVE) {
            return obj.toString().equalsIgnoreCase(obj2.toString());
        }
        return obj.equals(obj2);
    }

    private boolean notEqual(Object obj, Object obj2) {
        return !checkEqual(obj, obj2);
    }

    private boolean startsWith(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof String)) {
            return false;
        }
        String string = obj.toString();
        String string2 = obj2.toString();
        String str = this.option == Option.CASE_INSENSITIVE ? "(?i)" : "";
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(Pattern.quote(string2));
        sb.append(".*");
        return string.matches(sb.toString());
    }

    private boolean endsWith(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof String)) {
            return false;
        }
        String string = obj.toString();
        String string2 = obj2.toString();
        String str = this.option == Option.CASE_INSENSITIVE ? "(?i)" : "";
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(".*");
        sb.append(Pattern.quote(string2));
        return string.matches(sb.toString());
    }

    private boolean greaterThan(Object obj, Object obj2) {
        Double dTryParseDouble = tryParseDouble(obj);
        Double dTryParseDouble2 = tryParseDouble(obj2);
        return (dTryParseDouble == null || dTryParseDouble2 == null || dTryParseDouble.doubleValue() <= dTryParseDouble2.doubleValue()) ? false : true;
    }

    private boolean greaterThanEquals(Object obj, Object obj2) {
        Double dTryParseDouble = tryParseDouble(obj);
        Double dTryParseDouble2 = tryParseDouble(obj2);
        return (dTryParseDouble == null || dTryParseDouble2 == null || dTryParseDouble.doubleValue() < dTryParseDouble2.doubleValue()) ? false : true;
    }

    private boolean lesserThan(Object obj, Object obj2) {
        Double dTryParseDouble = tryParseDouble(obj);
        Double dTryParseDouble2 = tryParseDouble(obj2);
        return (dTryParseDouble == null || dTryParseDouble2 == null || dTryParseDouble.doubleValue() >= dTryParseDouble2.doubleValue()) ? false : true;
    }

    private boolean lesserThanOrEqual(Object obj, Object obj2) {
        Double dTryParseDouble = tryParseDouble(obj);
        Double dTryParseDouble2 = tryParseDouble(obj2);
        return (dTryParseDouble == null || dTryParseDouble2 == null || dTryParseDouble.doubleValue() > dTryParseDouble2.doubleValue()) ? false : true;
    }

    private boolean contains(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof String)) {
            return false;
        }
        String string = obj.toString();
        String string2 = obj2.toString();
        if (this.option == Option.CASE_INSENSITIVE) {
            string = string.toLowerCase();
            string2 = string2.toLowerCase();
        }
        return string.contains(string2);
    }

    private boolean notContains(Object obj, Object obj2) {
        return !contains(obj, obj2);
    }

    private Double tryParseDouble(Object obj) {
        try {
            return Double.valueOf(obj.toString());
        } catch (Exception unused) {
            return null;
        }
    }
}
