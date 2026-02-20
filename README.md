# Use Docker to containerize Spring Boot app

1. Build image:
    
    ```shell
    docker build -t hyper-web-app .
    ```

2. Run container:

    ```shell
    docker run -p 8080:8080 hyper-web-app
    ```
   
3. Open http://localhost:8080/