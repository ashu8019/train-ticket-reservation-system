package com.trainbook.util;

import java.sql.Connection;
import java.sql.SQLException;
import javax.sql.DataSource;

import org.springframework.stereotype.Component;

import com.trainbook.model.TrainException;
import com.trainbook.constants.ResponseCode;

/**
 * Compatibility bridge for the legacy JDBC services, backed by Spring Boot's
 * pooled DataSource rather than a process-wide DriverManager connection.
 */
@Component
public class DBUtil {

	private static DataSource dataSource;

	public DBUtil(DataSource springDataSource) {
		DBUtil.dataSource = springDataSource;
	}

	public static Connection getConnection() throws TrainException {
		if (dataSource == null) {
			throw new TrainException(ResponseCode.DATABASE_CONNECTION_FAILURE);
		}
		try {
			return dataSource.getConnection();
		} catch (SQLException e) {
			throw new TrainException(e.getMessage());
		}
	}
}
