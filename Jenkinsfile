pipeline {
    agent any

    stages {
        

         stage('Execution of project') {
            parallel {
                
            
        
        stage('Executing the project on chrome') {
            steps {

                dir('chrome')
                {
                git credentialsId: '7cfbf121-238f-4386-ace9-ef405c41d624', url: 'https://github.com/gouravjawale100/ATT06juneBDDProject.git'
                catchError(buildResult: 'FAILURE', stageResult: 'FAILURE'){
                bat "mvn clean test -DcliBrowser=Chrome"
                }
            }
            }
            }

            stage('Executing the project on firefox') {
            steps {

                dir('firefox')
                {
                git credentialsId: '7cfbf121-238f-4386-ace9-ef405c41d624', url: 'https://github.com/gouravjawale100/ATT06juneBDDProject.git'
                catchError(buildResult: 'FAILURE', stageResult: 'FAILURE'){
                bat "mvn clean test -DcliBrowser=firefox"
                }
            }
            }
            }

       
        }
        }

        stage('completion of execution') {
            steps {
                echo 'Chrome and firefox execution completed'
            }
            }
            }

            post { 
        always { 
           emailext attachLog: true, attachmentsPattern: 'chrome/target/cucumberreport/report_*.html,firefox/target/cucumberreport/report_*.html', body: '''<div style="font-family: Arial, sans-serif; color: #2C3E50; line-height: 1.6;">
  <p>👋 <strong>Hi Team,</strong></p>

  <p>
    📄 Here is the <strong style="color: #2980B9;">Jenkins Execution Report</strong> for your reference.
    <br>
    📎 <em>Please find the attachment below.</em>
  </p>

  <p style="margin-top: 20px;">✅ <strong>Thanks & Regards,</strong><br>
  <span style="color: #16A085;">Your Name / Jenkins Bot</span></p>
</div>
''', subject: '$PROJECT_NAME - Build # $BUILD_NUMBER - $BUILD_STATUS! - Customized email notification from ATT morning on Chrome browser', to: 'att13sep1@gmail.com  gouravatttest@gmail.com'
        }
    }




       
}
