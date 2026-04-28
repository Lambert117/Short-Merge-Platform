from pydantic_settings import BaseSettings, SettingsConfigDict


class Settings(BaseSettings):
    internal_token: str = "change-me"
    model_config = SettingsConfigDict(env_prefix="SHORT_DRAMA_")


settings = Settings()
