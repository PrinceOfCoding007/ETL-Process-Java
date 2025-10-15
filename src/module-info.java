/**
 * 
 */
/**
 * 
 */
module ETLProjectSQLServerETLProcess {
    requires java.sql;        // <--- important for java.sql package
    requires java.net.http;   // for HttpClient
    requires java.json;
    
    exports com.etl.main;     // export your main package

}
