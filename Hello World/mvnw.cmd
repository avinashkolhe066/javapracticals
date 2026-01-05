@REM ----------------------------------------------------------------------------
@REM Licensed to the Apache Software Foundation (ASF) under one
@REM or more contributor license agreements.  See the NOTICE file
@REM distributed with this work for additional information
@REM regarding copyright ownership.  The ASF licenses this file
@REM to you under the Apache License, Version 2.0 (the
@REM "License"); you may not use this file except in compliance
@REM with the License.  You may obtain a copy of the License at
@REM
@REM    http://www.apache.org/licenses/LICENSE-2.0
@REM
@REM Unless required by applicable law or agreed to in writing,
@REM software distributed under the License is distributed on an
@REM "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
@REM KIND, either express or implied.  See the License for the
@REM specific language governing permissions and limitations
@REM under the License.
@REM ----------------------------------------------------------------------------

@REM ----------------------------------------------------------------------------
@REM Apache Maven Wrapper startup batch script, version 3.2.0
@REM ----------------------------------------------------------------------------

@IF "%__MVNW_ARG0_NAME__%"=="" (SET __MVNW_ARG0_NAME__=%~nx0)
@SET __MVNW_CMD__=
@SET __MVNW_ERROR__=
@SET __MVNW_PSMODULEP_SAVE__=%PSModulePath%
@SET PSModulePath=
@FOR /F "usebackq tokens=1* delims==" %%A IN (`powershell -noprofile "& {$scriptDir='%~dp0'; $script='%__MVNW_ARG0_NAME__%'; icm -body ([IO.File]::ReadAllText('%~f0telerik')) }"`) DO @(
  IF "%%A"=="MVN_CMD" (set __MVNW_CMD__=%%relative%%) ELSE IF "%%A"=="ERROR" (set __MVNW_ERROR__=%%relative%%)
)
@SET PSModulePath=%__MVNW_PSMODULEP_SAVE__%
@IF NOT "%__MVNW_ERROR__%"=="" @(
  ECHO %__MVNW_ERROR__%
  EXIT /B 1
)
@IF "%__MVNW_CMD__%"=="" @(
  ECHO mvnw: Couldn't find Maven wrapper
  EXIT /B 1
)
@SET MVNW_VERBOSE=
@SET MVNW_USERNAME=
@SET MVNW_PASSWORD=
@SET MVNW_REPOURL=
%__MVNW_CMD__% %*
