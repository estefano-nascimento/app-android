package com.samsung.android.sdk.samsungpay.v2;

import android.os.Bundle;
import android.text.TextUtils;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import com.samsung.android.sdk.samsungpay.v2.card.AddCardInfo;
import com.samsung.android.sdk.samsungpay.v2.card.Card;
import com.samsung.android.sdk.samsungpay.v2.card.IdvVerifyInfo;
import com.samsung.android.sdk.samsungpay.v2.card.TransitCard;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import com.samsung.android.sdk.samsungpay.v2.payment.sheet.AmountConstants;
import com.samsung.android.sdk.samsungpay.v2.service.RequestType;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public class ApiLevelTable {
    public static final String TAG = "SPAYSDK:ApiLevelTable";
    private static ApiLevelTable sInstance;
    private static final Class[] STATIC_FIELD_MAPPING_CLASS = {SpaySdk.class, PaymentManager.class, WatchManager.class, AddCardInfo.class, Card.class, TransitCard.class, IdvVerifyInfo.class, AmountConstants.class, RequestType.ALL.getClass()};
    private static final Class[] VARIABLE_CHECKING_CLASS = {AddCardInfo.class};
    private HashMap<String, FieldInfo> mStaticFieldTable = new HashMap<>();
    private HashMap<String, ArrayList<String>> mClassVariableTable = new HashMap<>();
    private SpaySdk.SdkApiLevel mPartnerDefinedApiLevel = SpaySdk.SdkApiLevel.LEVEL_UNKNOWN;

    private void throwException(String str) {
    }

    static class FieldInfo {
        SpaySdk.SdkApiLevel apiLevel;
        boolean checkValue;
        String name;

        public FieldInfo(String str, ParamInfo paramInfo) {
            this.apiLevel = paramInfo.since();
            this.checkValue = paramInfo.checkValue();
            this.name = str;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.name);
            sb.append(" (since: ");
            sb.append(this.apiLevel);
            sb.append(")");
            return sb.toString();
        }
    }

    private ApiLevelTable() {
        for (Class cls : STATIC_FIELD_MAPPING_CLASS) {
            createStaticFieldTable(cls);
        }
        for (Class cls2 : VARIABLE_CHECKING_CLASS) {
            createClassVariableTable(cls2);
        }
    }

    public static ApiLevelTable getInstance() {
        ApiLevelTable apiLevelTable;
        synchronized (ApiLevelTable.class) {
            if (sInstance == null) {
                sInstance = new ApiLevelTable();
            }
            apiLevelTable = sInstance;
        }
        return apiLevelTable;
    }

    private void createStaticFieldTable(Class cls) {
        String strCreateStringKeyForEnum;
        for (Field field : cls.getDeclaredFields()) {
            ParamInfo paramInfo = (ParamInfo) field.getAnnotation(ParamInfo.class);
            if (paramInfo != null) {
                try {
                    if (field.getType() == String.class) {
                        strCreateStringKeyForEnum = field.get(cls).toString();
                    } else if (field.getType().isEnum()) {
                        strCreateStringKeyForEnum = createStringKeyForEnum(field.get(cls));
                    }
                    FieldInfo fieldInfo = new FieldInfo(field.getName(), paramInfo);
                    if (this.mStaticFieldTable.containsKey(strCreateStringKeyForEnum)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Field ");
                        sb.append(fieldInfo);
                        sb.append(" with value '");
                        sb.append(strCreateStringKeyForEnum);
                        sb.append("' is defined twice");
                        throwException(sb.toString());
                    } else {
                        this.mStaticFieldTable.put(strCreateStringKeyForEnum, fieldInfo);
                    }
                } catch (IllegalAccessException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private void createClassVariableTable(Class cls) {
        Field[] declaredFields = cls.getDeclaredFields();
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            for (Field field : declaredFields) {
                field.setAccessible(true);
                if (field.getAnnotation(CheckApiLevel.class) != null) {
                    field.getName();
                    if (field.getType() != String.class && field.getType() != Bundle.class) {
                        throwException("Only String and Bundle variable are supported");
                    } else {
                        arrayList.add(field.getName());
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.mClassVariableTable.put(cls.getSimpleName(), arrayList);
    }

    public boolean valueNotDefinedInPartnerApiLevel(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj.getClass().isEnum()) {
            obj = createStringKeyForEnum(obj);
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (!TextUtils.isEmpty(str) && this.mStaticFieldTable.containsKey(str) && this.mStaticFieldTable.get(str).apiLevel.compareTo(this.mPartnerDefinedApiLevel) > 0) {
                return true;
            }
        } else if (obj instanceof Bundle) {
            Bundle bundle = (Bundle) obj;
            for (String str2 : bundle.keySet()) {
                FieldInfo fieldInfo = this.mStaticFieldTable.get(str2);
                if (fieldInfo != null) {
                    if (valueNotDefinedInPartnerApiLevel(str2)) {
                        return true;
                    }
                    if (fieldInfo.checkValue && valueNotDefinedInPartnerApiLevel(bundle.getString(str2, null))) {
                        return true;
                    }
                }
            }
        } else {
            StringBuilder sb = new StringBuilder("Not checking support for ");
            sb.append(obj.getClass());
            throwException(sb.toString());
        }
        return false;
    }

    public boolean findFieldContainsNotDefinedValue(Object obj) {
        if (obj == null) {
            return false;
        }
        if (!this.mClassVariableTable.containsKey(obj.getClass().getSimpleName())) {
            StringBuilder sb = new StringBuilder("Not checking support for ");
            sb.append(obj.getClass());
            throwException(sb.toString());
            return false;
        }
        Class<?> cls = obj.getClass();
        try {
            Iterator<String> it = this.mClassVariableTable.get(cls.getSimpleName()).iterator();
            while (it.hasNext()) {
                Field declaredField = cls.getDeclaredField(it.next());
                declaredField.setAccessible(true);
                if (declaredField.getType() == String.class || declaredField.getType() == Bundle.class) {
                    if (valueNotDefinedInPartnerApiLevel(declaredField.get(obj))) {
                        return true;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    private String createStringKeyForEnum(Object obj) {
        if (obj == null || !obj.getClass().isEnum()) {
            StringBuilder sb = new StringBuilder();
            sb.append(obj);
            sb.append("is not an enum");
            throwException(sb.toString());
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(obj.getClass().getSimpleName());
        sb2.append(".");
        sb2.append(obj.toString());
        return sb2.toString();
    }

    public void setPartnerDefinedApiLevel(SpaySdk.SdkApiLevel sdkApiLevel) {
        this.mPartnerDefinedApiLevel = sdkApiLevel;
    }

    public SpaySdk.SdkApiLevel getPartnerDefinedApiLevel() {
        return this.mPartnerDefinedApiLevel;
    }
}
