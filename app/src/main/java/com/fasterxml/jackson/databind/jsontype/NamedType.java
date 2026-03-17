package com.fasterxml.jackson.databind.jsontype;

import com.google.maps.android.BuildConfig;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class NamedType implements Serializable {
    private static final long serialVersionUID = 1;
    protected final Class<?> _class;
    protected final int _hashCode;
    protected String _name;

    public NamedType(Class<?> cls) {
        this(cls, null);
    }

    public NamedType(Class<?> cls, String str) {
        this._class = cls;
        this._hashCode = cls.getName().hashCode() + (str == null ? 0 : str.hashCode());
        setName(str);
    }

    public final void setName(String str) {
        if (str == null || str.isEmpty()) {
            str = null;
        }
        this._name = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        NamedType namedType = (NamedType) obj;
        return this._class == namedType._class && Objects.equals(this._name, namedType._name);
    }

    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder("[NamedType, class ");
        sb.append(this._class.getName());
        sb.append(", name: ");
        if (this._name == null) {
            string = BuildConfig.TRAVIS;
        } else {
            StringBuilder sb2 = new StringBuilder("'");
            sb2.append(this._name);
            sb2.append("'");
            string = sb2.toString();
        }
        sb.append(string);
        sb.append("]");
        return sb.toString();
    }

    public final int hashCode() {
        return this._hashCode;
    }

    public final boolean hasName() {
        return this._name != null;
    }

    public final Class<?> getType() {
        return this._class;
    }

    public final String getName() {
        return this._name;
    }
}
