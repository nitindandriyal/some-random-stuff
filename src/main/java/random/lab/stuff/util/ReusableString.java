package random.lab.stuff.util;

import java.io.IOException;

public class ReusableString implements CharSequence, Appendable {
    private final StringBuilder builder;
    private int hashCode = 0;

    public ReusableString() {
        builder = new StringBuilder();
    }

    public ReusableString(final CharSequence toInitWith) {
        builder = new StringBuilder(toInitWith);
    }

    public ReusableString init() {
        builder.setLength(0);
        return this;
    }

    public ReusableString init(final CharSequence toInitWith) {
        builder.setLength(0);
        builder.append(toInitWith);
        return this;
    }

    public ReusableString append(final CharSequence toAppend) {
        builder.append(toAppend);
        return this;
    }

    @Override
    public Appendable append(CharSequence csq, int start, int end) throws IOException {
        return builder.append(csq, start, end);
    }

    @Override
    public Appendable append(char c) throws IOException {
        return builder.append(c);
    }

    public ReusableString reset() {
        builder.setLength(0);
        return this;
    }

    @Override
    public String toString() {
        return this.builder.toString();
    }

    @Override
    public int length() {
        return builder.length();
    }

    @Override
    public char charAt(int index) {
        return builder.charAt(builder.charAt(index));
    }

    @Override
    public CharSequence subSequence(int start, int end) {
        return builder.subSequence(start, end);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null) {
            return false;
        }
        if (this == o) {
            return true;
        }
        if (o instanceof CharSequence c) {
            if (c.length() != length()) {
                return false;
            }
            for (int i = 0; i < length(); i++) {
                if (builder.charAt(i) != c.charAt(i)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public int hashCode() {
        if (hashCode == 0) {
            for (int i = 0; i < length(); i++) {
                hashCode = 31 * hashCode + charAt(i);
            }
        }
        return hashCode;
    }
}
