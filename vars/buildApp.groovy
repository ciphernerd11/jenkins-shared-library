def call() {
  stage('Build Application') {
    echo "Building Application..."
    sh '''
      echo "Simulating build"
      sleep 2
    '''
  }
}
