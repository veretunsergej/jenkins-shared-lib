def call(Map config = [:]) {
    String image = config.image
    String name  = config.containerName
    String port  = config.port

    sh """
        docker rm -f "${name}" || true
        docker run -d \
          --name "${name}" \
          --expose "${port}" \
          -p "${port}:3000" \
          "${image}"
    """
}