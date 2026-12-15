def call(String dockerfile = 'Dockerfile') {
    sh "docker run --rm -i hadolint/hadolint < ${dockerfile}"
}