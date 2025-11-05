-- Create databases for each microservice
CREATE DATABASE mss301summer25dbaccount;
CREATE DATABASE mss301summer25dbbrand;
CREATE DATABASE mss301summer25dbblindbox;

-- Grant permissions
GRANT ALL PRIVILEGES ON DATABASE mss301summer25dbaccount TO postgres;
GRANT ALL PRIVILEGES ON DATABASE mss301summer25dbbrand TO postgres;
GRANT ALL PRIVILEGES ON DATABASE mss301summer25dbblindbox TO postgres;