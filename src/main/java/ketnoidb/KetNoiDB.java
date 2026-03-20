package ketnoidb;

import java.sql.Connection;
import java.sql.DriverManager;

public class KetNoiDB {
	public Connection cn;
	public void KetNoiDB() throws Exception{
		Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
		cn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=DatMon;userName=sa;password=123;trustServerCertificate=true");
		System.out.println("Ket noi thanh cong!!");
	}
}
