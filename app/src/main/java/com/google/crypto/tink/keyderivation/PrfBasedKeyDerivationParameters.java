package com.google.crypto.tink.keyderivation;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.prf.PrfParameters;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Immutable
public final class PrfBasedKeyDerivationParameters extends KeyDerivationParameters {
    private final Parameters derivedKeyParameters;
    private final PrfParameters prfParameters;

    public static class Builder {

        @Nullable
        private PrfParameters prfParameters = null;

        @Nullable
        private Parameters derivedKeyParameters = null;

        public PrfBasedKeyDerivationParameters build() throws GeneralSecurityException {
            PrfParameters prfParameters = this.prfParameters;
            if (prfParameters == null) {
                throw new GeneralSecurityException("PrfParameters must be set.");
            }
            Parameters parameters = this.derivedKeyParameters;
            if (parameters == null) {
                throw new GeneralSecurityException("DerivedKeyParameters must be set.");
            }
            return new PrfBasedKeyDerivationParameters(prfParameters, parameters);
        }

        public Builder setPrfParameters(PrfParameters prfParameters) {
            this.prfParameters = prfParameters;
            return this;
        }

        public Builder setDerivedKeyParameters(Parameters parameters) {
            this.derivedKeyParameters = parameters;
            return this;
        }
    }

    private PrfBasedKeyDerivationParameters(PrfParameters prfParameters, Parameters parameters) {
        this.prfParameters = prfParameters;
        this.derivedKeyParameters = parameters;
    }

    public static Builder builder() {
        return new Builder();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof PrfBasedKeyDerivationParameters)) {
            return false;
        }
        PrfBasedKeyDerivationParameters prfBasedKeyDerivationParameters = (PrfBasedKeyDerivationParameters) obj;
        return prfBasedKeyDerivationParameters.getPrfParameters().equals(getPrfParameters()) && prfBasedKeyDerivationParameters.getDerivedKeyParameters().equals(getDerivedKeyParameters());
    }

    public final int hashCode() {
        return Objects.hash(PrfBasedKeyDerivationParameters.class, this.prfParameters, this.derivedKeyParameters);
    }

    public final String toString() {
        return String.format("PrfBasedKeyDerivationParameters(%s, %s)", this.prfParameters, this.derivedKeyParameters);
    }

    public final PrfParameters getPrfParameters() {
        return this.prfParameters;
    }

    @Override // com.google.crypto.tink.keyderivation.KeyDerivationParameters
    public final Parameters getDerivedKeyParameters() {
        return this.derivedKeyParameters;
    }
}
