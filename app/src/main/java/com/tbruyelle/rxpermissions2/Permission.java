package com.tbruyelle.rxpermissions2;

import io.reactivex.Observable;
import io.reactivex.functions.BiConsumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class Permission {
    public final boolean ColorUtils;
    public final boolean ColorUtilsCompanion;
    public final String IsEnabledMessage;

    public Permission(String str, boolean z, boolean z2) {
        this.IsEnabledMessage = str;
        this.ColorUtils = z;
        this.ColorUtilsCompanion = z2;
    }

    public Permission(List<Permission> list) {
        this.IsEnabledMessage = ((StringBuilder) Observable.fromIterable(list).map(new Function<Permission, String>() { // from class: com.tbruyelle.rxpermissions2.Permission.2
            @Override // io.reactivex.functions.Function
            public /* bridge */ /* synthetic */ String apply(Permission permission) throws Exception {
                return permission.IsEnabledMessage;
            }
        }).collectInto(new StringBuilder(), new BiConsumer<StringBuilder, String>() { // from class: com.tbruyelle.rxpermissions2.Permission.1
            @Override // io.reactivex.functions.BiConsumer
            public final /* synthetic */ void IsEnabledMessageCompanion(StringBuilder sb, String str) throws Exception {
                StringBuilder sb2 = sb;
                String str2 = str;
                if (sb2.length() == 0) {
                    sb2.append(str2);
                } else {
                    sb2.append(", ");
                    sb2.append(str2);
                }
            }
        }).blockingGet()).toString();
        this.ColorUtils = Observable.fromIterable(list).all(new Predicate<Permission>() { // from class: com.tbruyelle.rxpermissions2.Permission.3
            @Override // io.reactivex.functions.Predicate
            public /* bridge */ /* synthetic */ boolean test(Permission permission) throws Exception {
                return permission.ColorUtils;
            }
        }).blockingGet().booleanValue();
        this.ColorUtilsCompanion = Observable.fromIterable(list).any(new Predicate<Permission>() { // from class: com.tbruyelle.rxpermissions2.Permission.4
            @Override // io.reactivex.functions.Predicate
            public /* bridge */ /* synthetic */ boolean test(Permission permission) throws Exception {
                return permission.ColorUtilsCompanion;
            }
        }).blockingGet().booleanValue();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Permission permission = (Permission) obj;
        if (this.ColorUtils == permission.ColorUtils && this.ColorUtilsCompanion == permission.ColorUtilsCompanion) {
            return this.IsEnabledMessage.equals(permission.IsEnabledMessage);
        }
        return false;
    }

    public int hashCode() {
        return (((this.IsEnabledMessage.hashCode() * 31) + (this.ColorUtils ? 1 : 0)) * 31) + (this.ColorUtilsCompanion ? 1 : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Permission{name='");
        sb.append(this.IsEnabledMessage);
        sb.append("', granted=");
        sb.append(this.ColorUtils);
        sb.append(", shouldShowRequestPermissionRationale=");
        sb.append(this.ColorUtilsCompanion);
        sb.append('}');
        return sb.toString();
    }
}
