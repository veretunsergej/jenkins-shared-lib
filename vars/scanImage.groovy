def call(String image, String severity = 'HIGH,CRITICAL', int exitCode = 0) {
    sh """
        docker run --rm \
          -v /var/run/docker.sock:/var/run/docker.sock \
          aquasec/trivy:latest image \
          --severity ${severity} \
          --exit-code ${exitCode} \
          "${image}"
    """
}