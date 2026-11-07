package com.jquinss.passwordmanager.factories;

import javax.sql.DataSource;

import com.jquinss.passwordmanager.enums.DataSourceType;
import javafx.util.Pair;
import org.sqlite.SQLiteConfig;
import org.sqlite.SQLiteDataSource;

import java.util.Properties;

public class DataSourceFactory {
    private DataSourceFactory() {}
    public static DataSource getDataSource(DataSourceType type, String URL, Pair<String, String>... keyValuePairs) {
        if (type == DataSourceType.SQLITE) {
            SQLiteDataSource sqLiteDataSource = new SQLiteDataSource(buildSQLiteConfig(keyValuePairs));
            sqLiteDataSource.setUrl(URL);
            return sqLiteDataSource;
        }
        else {
            throw new IllegalArgumentException();
        }
    }

    private static SQLiteConfig buildSQLiteConfig(Pair<String, String>... keyValuePairs) {
        if (keyValuePairs.length > 0) {
            Properties props = new Properties();
            for (Pair<String, String> keyValuePair : keyValuePairs) {
                props.setProperty(keyValuePair.getKey(), keyValuePair.getValue());
            }
            return new SQLiteConfig(props);
        }
        else {
            return new SQLiteConfig();
        }
    }
}
